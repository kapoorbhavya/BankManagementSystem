import service.BankService;
import model.Account;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try {

            Scanner sc = new Scanner(System.in);
            BankService bankService = new BankService();

            while (true) {

                System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
                System.out.println("1. Create Account");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        bankService.createAccount(sc);
                        break;

                    case 2:
                        Account acc = bankService.login(sc);

                        if (acc != null) {
                            userMenu(sc, bankService, acc);
                        }
                        break;

                    case 3:
                        bankService.save();
                        System.out.println("Thank you for using Bank System!");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading/saving file!");
        }
    }


    // ================= USER DASHBOARD AFTER LOGIN =================

    private static void userMenu(Scanner sc, BankService bankService, Account acc) {

        while (true) {

            System.out.println("\n===== USER DASHBOARD =====");
            System.out.println("Welcome, " + acc.getUsername());
            System.out.println("1. View Balance");
            System.out.println("2. Mini Statement");
            System.out.println("3. Transfer Funds");
            System.out.println("4. Transaction History");
            System.out.println("5. Manage Beneficiaries");
            System.out.println("6. Change Password");
            System.out.println("7. Loan Services");
            System.out.println("8. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    bankService.viewBalance(acc);
                    break;

                case 2:
                    bankService.miniStatement(acc);
                    break;

                case 3:
                    bankService.transferFunds(sc, acc);
                    break;

                case 4:
                    bankService.transactionHistory(acc);
                    break;

                case 5:
                    bankService.manageBeneficiaries(sc, acc);
                    break;

                case 6:
                    bankService.changePassword(sc, acc);
                    break;

                case 7:
                    bankService.loanServices(sc, acc);
                    break;

                case 8:
                    bankService.save();

                    System.out.println("Logged out successfully!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
