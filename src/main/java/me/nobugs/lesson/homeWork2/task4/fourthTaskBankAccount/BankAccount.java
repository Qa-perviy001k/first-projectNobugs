package me.nobugs.lesson.homeWork2.task4.fourthTaskBankAccount;

public class BankAccount {
    String owner;
    double balance;

    BankAccount(String newOwner,double newBalance) {
        this.owner = newOwner;
        this.balance = newBalance;
    }

    String getOwner() {
        return this.owner;
    }

    double getBalance() {
        return this.balance;
    }

    void setOwner(String newOwner) {
        this.owner = newOwner;
    }

    void setBalance(double newBalance) {
        this.balance = newBalance;
    }

    public double deposit(double amount) {
        balance += amount;
        return balance;
    }

    public double withdraw(double amount) {
        balance -= amount;
        return balance;
    }
        void printBalance() {
            System.out.println("Баланс счета: " + balance);
        }

    }
