package com.itvedant.flightmodeloop.polymorphism;

public class Flight {

    String flightNumber;
    String source;
    String destination;
    double baseFare;

    // Zero-argument constructor
    public Flight() {
        System.out.println("Flight object created using zero constructor");
    }

    // Parameterized constructor
    public Flight(String flightNumber, String source,
                  String destination, double baseFare) {

        this(); // Calls zero-argument constructor

        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    // Calculate fare without discount
    public double calculateFare() {
        return baseFare;
    }

    // toString method
    public String toString() {
        return "Flight [flightNumber=" + flightNumber
                + ", source=" + source
                + ", destination=" + destination
                + ", baseFare=" + baseFare + "]";
    }

    // Calculate fare after discount
    public double calculateFare(double discount) {
        return baseFare - discount;
    }

    public static void main(String[] args) {

        double totalFare;

        Flight flight = new Flight("A158", "Mumbai", "Delhi", 4000.00);

        System.out.println(flight);

        totalFare = flight.calculateFare();
        System.out.println("Total fare before discount is Rs. " + totalFare);

        totalFare = flight.calculateFare(500);
        System.out.println("Total fare after discount is Rs. " + totalFare);
    }
}

