package service;

import model.Account;
import model.Transaction;
import storage.FileManager;
import util.PasswordUtil;
import util.ValidationUtil;

import java.io.IOException;
import java.util.*;

public class BankService {

    private List<Account> accounts;
    private Map<String, Account> usernameMap;
    private int nextAccountNumber = 1001;

    public BankService() throws IOException {

        accounts = FileManager.loadAccounts();
        usernameMap = new HashMap<>();

        for (Account acc : accounts) {
            usernameMap.put(acc.getUsername(), acc);
            nextAccountNumber = Math.max(nextAccountNumber, acc.getAccountNumber() + 1);
        }
    }

    // ================= CREATE ACCOUNT =================

    public void createAccount(Scanner sc) {

        System.out.println("\n===== CREATE ACCOUNT =====");

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
        String dob = sc.nextLine();

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Mobile Number: ");
        String mobile = sc.nextLine();

        if (!ValidationUtil.isValidMobile(mobile)) {
            System.out.println("Invalid Mobile Number!");
            return;
        }

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter Aadhaar Number: ");
        String aadhaar = sc.nextLine();

        if (!ValidationUtil.isValidAadhaar(aadhaar)) {
            System.out.println("Invalid Aadhaar Number!");
            return;
        }

        System.out.print("Enter PAN Number: ");
        String pan = sc.nextLine();

        if (!ValidationUtil.isValidPan(pan)) {
            System.out.println("Invalid PAN!");
            return;
        }

        System.out.print("Enter Account Type (Savings/Current): ");
        String accountType = sc.nextLine();

       System.out.print("Enter Initial Deposit: ");
        String depositInput = sc.nextLine().replaceAll("[^0-9.]", "");
        double balance = Double.parseDouble(depositInput);

        if (balance < 1000) {
            System.out.println("Minimum balance must be 1000!");
            return;
        }


        System.out.print("Create Username: ");
        String username = sc.nextLine();

        if (usernameMap.containsKey(username)) {
            System.out.println("Username already exists!");
            return;
        }

        System.out.print("Create Password: ");
        String password = sc.nextLine();

        if (!ValidationUtil.isStrongPassword(password)) {
            System.out.println("Weak Password!");
            return;
        }

        System.out.print("Create 4-digit Transaction PIN: ");
        String pin = sc.nextLine();

        if (!pin.matches("\\d{4}")) {
            System.out.println("Invalid PIN!");
            return;
        }

        System.out.print("Enter Security Question: ");
        String question = sc.nextLine();

        System.out.print("Enter Security Answer: ");
        String answer = sc.nextLine();

        int accountNumber = nextAccountNumber++;

        Account newAccount = new Account(
                accountNumber, name, dob, gender,
                mobile, email, address,
                aadhaar, pan, accountType,
                balance, username,
                PasswordUtil.hashPassword(password),
                pin, question, answer
        );

        // Add initial deposit transaction
        newAccount.addTransaction(new Transaction("Deposit", balance, "Initial Deposit"));

        accounts.add(newAccount);
        usernameMap.put(username, newAccount);

        saveToFile();

        System.out.println("\n✅ Account Created Successfully!");
        System.out.println("Your Account Number: " + accountNumber);
    }

    // ================= LOGIN =================

    public Account login(Scanner sc) {

        System.out.print("Username: ");
        String username = sc.next();

        System.out.print("Password: ");
        String password = sc.next();

        Account acc = usernameMap.get(username);

        if (acc == null) {
            System.out.println("Invalid Username!");
            return null;
        }

        if (!acc.getPasswordHash().equals(PasswordUtil.hashPassword(password))) {
            System.out.println("Wrong Password!");
            return null;
        }

        sc.nextLine();
        System.out.println("Login Successful!");
        return acc;
    }

    // ================= VIEW BALANCE =================

    public void viewBalance(Account acc) {
        System.out.println("Current Balance: ₹" + acc.getBalance());
    }

    // ================= MINI STATEMENT =================

    public void miniStatement(Account acc) {

        List<Transaction> txns = acc.getTransactions();
        int size = txns.size();

        if (size == 0) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\nLast 5 Transactions:");

        for (int i = Math.max(0, size - 5); i < size; i++) {
            System.out.println(txns.get(i));
        }
    }

    // ================= TRANSFER =================

    public void transferFunds(Scanner sc, Account sender) {

        System.out.print("Enter Receiver Username: ");
        String receiverUsername = sc.nextLine();

        if (receiverUsername.equals(sender.getUsername())) {
            System.out.println("Cannot transfer to yourself!");
            return;
        }

        Account receiver = usernameMap.get(receiverUsername);

        if (receiver == null) {
            System.out.println("Receiver not found!");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        if (amount <= 0 || amount > sender.getBalance()) {
            System.out.println("Invalid amount!");
            return;
        }

        System.out.print("Enter Transaction PIN: ");
        String pin = sc.nextLine();

        if (!sender.getPin().equals(pin)) {
            System.out.println("Incorrect PIN!");
            return;
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        sender.addTransaction(new Transaction("Transfer", amount, "Sent to " + receiverUsername));
        receiver.addTransaction(new Transaction("Transfer", amount, "Received from " + sender.getUsername()));

        saveToFile();

        System.out.println("Transfer Successful!");
    }

    // ================= TRANSACTION HISTORY =================

    public void transactionHistory(Account acc) {

        List<Transaction> txns = acc.getTransactions();

        if (txns.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction t : txns) {
            System.out.println(t);
        }
    }

    // ================= BENEFICIARY =================

    public void manageBeneficiaries(Scanner sc, Account acc) {

        System.out.println("1. Add Beneficiary");
        System.out.println("2. View Beneficiaries");

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            System.out.print("Enter Username to Add: ");
            String username = sc.nextLine();

            if (!usernameMap.containsKey(username)) {
                System.out.println("User does not exist!");
                return;
            }

            acc.getBeneficiaries().add(username);
            System.out.println("Beneficiary Added!");
        }
        else if (choice == 2) {

            if (acc.getBeneficiaries().isEmpty()) {
                System.out.println("No beneficiaries added.");
                return;
            }

            for (String b : acc.getBeneficiaries()) {
                System.out.println(b);
            }
        }
    }

    // ================= CHANGE PASSWORD =================

    public void changePassword(Scanner sc, Account acc) {

        System.out.print("Enter New Password: ");
        String newPass = sc.nextLine();

        if (!ValidationUtil.isStrongPassword(newPass)) {
            System.out.println("Weak Password!");
            return;
        }

        acc.setPasswordHash(PasswordUtil.hashPassword(newPass));
        saveToFile();

        System.out.println("Password Updated Successfully!");
    }

    // ================= LOAN =================

    public void loanServices(Scanner sc, Account acc) {

        System.out.print("Enter Loan Amount: ");
        double loan = sc.nextDouble();
        sc.nextLine();

        if (loan <= 0) {
            System.out.println("Invalid loan amount!");
            return;
        }

        acc.setBalance(acc.getBalance() + loan);
        acc.addTransaction(new Transaction("Loan", loan, "Loan Credited"));

        saveToFile();

        System.out.println("Loan Approved & Amount Credited!");
    }
    

    // ================= SAVE =================

    private void saveToFile() {
    try {
        FileManager.saveAccounts(accounts);
    } catch (IOException e) {
        System.out.println("Error saving data!");
    }
    }

    public void save() {
        saveToFile();
    }

}
