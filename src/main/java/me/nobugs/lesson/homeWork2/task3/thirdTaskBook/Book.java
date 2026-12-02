package me.nobugs.lesson.homeWork2.task3.thirdTaskBook;

public class Book {
    String title;
    String author;

    Book(String someTitle,String someAuthor) {
        this.title = someTitle;
        this.author = someAuthor;

    }

    String getTitle() {
        return this.title;
    }

    String getAuthor() {
        return this.author;
    }

    void setTitle(String newTitle) {
        this.title = newTitle;
    }

    void setAuthor(String newAuthor) {
        this.author = newAuthor;
    }

    void printIfo() {
        System.out.println("Автор книги: " + this.author + "\nНазвание книги: " + this.title);
    }

}



