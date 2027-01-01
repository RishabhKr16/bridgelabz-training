package com.capgemini.training.classesandobjects;

import java.util.Scanner;

public class MovieTicket {
    private String movieName;
    private String seatNumber;
    private double price;

    public MovieTicket(String movieName) {
        this.movieName = movieName;
        this.seatNumber = "Not booked";
        this.price = 0;
    }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }
    public String getSeatNumber() { return seatNumber; }
    public double getPrice() { return price; }

    public void bookTicket(String seatNumber, double price) {
        if (seatNumber == null || seatNumber.isBlank() || price <= 0) {
            System.out.println("Invalid seat number or price.");
            return;
        }
        this.seatNumber = seatNumber;
        this.price = price;
        System.out.println("Ticket booked successfully.");
    }

    public void displayDetails() {
        System.out.println("Movie: " + movieName);
        System.out.println("Seat: " + seatNumber);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter movie name: ");
        String movie = sc.nextLine();

        MovieTicket ticket = new MovieTicket(movie);
        System.out.print("Enter seat number: ");
        String seat = sc.nextLine();
        System.out.print("Enter ticket price: ");
        double price = sc.nextDouble();

        ticket.bookTicket(seat, price);
        ticket.displayDetails();
        sc.close();
    }
}
