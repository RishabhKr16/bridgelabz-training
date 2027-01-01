package com.capgemini.training.instanceofoperators;

class Vehicle {
    private static double registrationFee = 1500;

    private String ownerName;
    private String vehicleType;
    private final String registrationNumber;

    public Vehicle(String ownerName, String vehicleType, String registrationNumber) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
    }

    public void displayDetails() {
        System.out.println("Owner: " + ownerName);
        System.out.println("Vehicle type: " + vehicleType);
        System.out.println("Registration number: " + registrationNumber);
        System.out.println("Registration fee: " + registrationFee);
    }

    public static void updateRegistrationFee(double fee) {
        if (fee >= 0) {
            registrationFee = fee;
        }
    }
}

class VehicleDemo {
    public static void main(String[] args) {
        Object obj = new Vehicle("Karan", "Car", "KA01AB1234");

        Vehicle.updateRegistrationFee(2000);
        if (obj instanceof Vehicle) {
            Vehicle vehicle = (Vehicle) obj;
            vehicle.displayDetails();
        }
    }
}
