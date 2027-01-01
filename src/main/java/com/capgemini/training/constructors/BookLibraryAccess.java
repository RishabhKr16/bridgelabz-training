package com.capgemini.training.constructors;

class LibraryBook {
    public String ISBN;
    protected String title;
    private String author;

    public LibraryBook(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        setAuthor(author);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

class EBook extends LibraryBook {
    public EBook(String ISBN, String title, String author) {
        super(ISBN, title, author);
    }

    public void displayDetails() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + getAuthor());
    }
}

public class BookLibraryAccess {
    public static void main(String[] args) {
        EBook book = new EBook("978-013", "Java Basics", "James");
        book.displayDetails();
        book.setAuthor("James Gosling");
        System.out.println("Updated author: " + book.getAuthor());
    }
}