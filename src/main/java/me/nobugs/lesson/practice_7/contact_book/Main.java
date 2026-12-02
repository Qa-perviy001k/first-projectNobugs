package me.nobugs.lesson.practice_7.contact_book;

public class Main {
    public static void main(String[] args) {
        ContactBook contactBook = new ContactBook();

        contactBook.addContact("Василий",1233);
        contactBook.addContact("Никита",1244);

        contactBook.printContacts();

        contactBook.updatePhone("Никита", 2212);
        contactBook.printContacts();


    }
}
