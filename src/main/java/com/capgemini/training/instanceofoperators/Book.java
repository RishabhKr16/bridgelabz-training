package com.capgemini.training.instanceofoperators;

class Book {
    private static String libraryName = "City Library";

    private String title;
    private String author;
    private final String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public void displayDetails() {
        System.out.println("Library: " + libraryName);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
    }

    public static void displayLibraryName() {
        System.out.println("Library: " + libraryName);
    }
}

class BookDemo {
    public static void main(String[] args) {
        Object obj = new Book("Java Basics", "James", "978-013");

        Book.displayLibraryName();
        if (obj instanceof Book) {
            Book book = (Book) obj;
            book.displayDetails();
        }
    }
}
