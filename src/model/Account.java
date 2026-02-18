package model;

import java.util.*;

public class Account {

    // ================= FIELDS =================

    private int accountNumber;
    private String name;
    private String dob;
    private String gender;
    private String mobile;
    private String email;
    private String address;
    private String aadhaar;
    private String pan;
    private String accountType;
    private double balance;
    private String username;
    private String passwordHash;
    private String pin;
    private String question;
    private String answer;

    private List<Transaction> transactions = new ArrayList<>();
    private List<String> beneficiaries = new ArrayList<>();


    // ================= CONSTRUCTOR =================

    public Account(int accountNumber,
                   String name,
                   String dob,
                   String gender,
                   String mobile,
                   String email,
                   String address,
                   String aadhaar,
                   String pan,
                   String accountType,
                   double balance,
                   String username,
                   String passwordHash,
                   String pin,
                   String question,
                   String answer) {

        this.accountNumber = accountNumber;
        this.name = name;
        this.dob = dob;
        this.gender = gender;
        this.mobile = mobile;
        this.email = email;
        this.address = address;
        this.aadhaar = aadhaar;
        this.pan = pan;
        this.accountType = accountType;
        this.balance = balance;
        this.username = username;
        this.passwordHash = passwordHash;
        this.pin = pin;
        this.question = question;
        this.answer = answer;
    }


    // ================= GETTERS =================

    public int getAccountNumber() { return accountNumber; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public double getBalance() { return balance; }
    public String getPin() { return pin; }
    public List<Transaction> getTransactions() { return transactions; }
    public List<String> getBeneficiaries() { return beneficiaries; }


    // ================= SETTERS =================

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }


    // ================= FILE SAVE METHOD =================

    public String toFileString() {
        return accountNumber + "," +
               name + "," +
               dob + "," +
               gender + "," +
               mobile + "," +
               email + "," +
               address + "," +
               aadhaar + "," +
               pan + "," +
               accountType + "," +
               balance + "," +
               username + "," +
               passwordHash + "," +
               pin + "," +
               question + "," +
               answer;
    }
}
