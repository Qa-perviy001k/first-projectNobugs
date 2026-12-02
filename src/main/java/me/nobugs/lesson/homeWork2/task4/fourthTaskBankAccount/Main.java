package me.nobugs.lesson.homeWork2.task4.fourthTaskBankAccount;

public class Main {
    public static void main(String[] args) {
        BankAccount ba = new BankAccount("Виктор",100.22);
        ba.printBalance();
        ba.deposit(120);
        ba.withdraw(50);
        ba.printBalance();

    }
}
