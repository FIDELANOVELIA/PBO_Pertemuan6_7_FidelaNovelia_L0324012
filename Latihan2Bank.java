/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan1;

/**
 *
 * @author ASUS
 */
public class Latihan2Bank {
    // Kelas induk
    static class Account {
        protected String accNo;
        protected double balance;

        public Account(String accNo, double balance) {
            this.accNo = accNo;
            this.balance = balance;
        }

        public void display() {
            System.out.println(accNo + " | Balance: " + balance);
        }
    }

    // Subclass SavingsAccount
    static class SavingsAccount extends Account {
        private double interestRate;

        public SavingsAccount(String accNo, double balance, double interestRate) {
            super(accNo, balance);
            this.interestRate = interestRate;
        }

        public void addInterest() {
            balance += balance * interestRate;
        }
    }

    // Subclass CheckingAccount
    static class CheckingAccount extends Account {
        private double overdraftLimit;

        public CheckingAccount(String accNo, double balance, double overdraftLimit) {
            super(accNo, balance);
            this.overdraftLimit = overdraftLimit;
        }
    }

    // Main method
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount("A001", 1000, 0.05),
            new CheckingAccount("A002", 2000, 500),
            new SavingsAccount("A003", 1500, 0.03)
        };

        for (Account acc : accounts) {
            if (acc instanceof SavingsAccount) {
                ((SavingsAccount) acc).addInterest();
            }
            acc.display();
        }
    }
}

