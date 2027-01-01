package com.capgemini.training.instanceofoperators;

class Patient {
    private static String hospitalName = "City Hospital";
    private static int totalPatients = 0;

    private String name;
    private int age;
    private String ailment;
    private final String patientID;

    public Patient(String name, int age, String ailment, String patientID) {
        this.name = name;
        this.age = age;
        this.ailment = ailment;
        this.patientID = patientID;
        totalPatients++;
    }

    public void displayDetails() {
        System.out.println("Hospital: " + hospitalName);
        System.out.println("Patient ID: " + patientID);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Ailment: " + ailment);
    }

    public static int getTotalPatients() {
        return totalPatients;
    }
}

class PatientDemo {
    public static void main(String[] args) {
        Object obj = new Patient("Meera", 35, "Fever", "PT101");

        if (obj instanceof Patient) {
            Patient patient = (Patient) obj;
            patient.displayDetails();
        }

        System.out.println("Total patients: " + Patient.getTotalPatients());
    }
}
