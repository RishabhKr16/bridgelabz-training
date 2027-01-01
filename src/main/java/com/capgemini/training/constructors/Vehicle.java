package com.capgemini.training.constructors;

public class Vehicle {
    private String ownerName;
    private String vehicleType;
    private static double registrationFee = 1500;

    public Vehicle(String ownerName, String vehicleType) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    public void displayVehicleDetails() {
        System.out.println("Owner: " + ownerName);
        System.out.println("Vehicle: " + vehicleType);
        System.out.println("Registration fee: " + registrationFee);
    }

    public static void updateRegistrationFee(double fee) {
        if (fee >= 0) {
            registrationFee = fee;
        }
    }

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("Aman", "Car");
        Vehicle v2 = new Vehicle("Riya", "Bike");
        v1.displayVehicleDetails();
        Vehicle.updateRegistrationFee(2000);
        v2.displayVehicleDetails();
    }
}