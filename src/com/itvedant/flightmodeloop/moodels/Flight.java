package com.itvedant.flightmodeloop.moodels;

import java.util.Scanner;

public class Flight {

    String airlineName, source, destination, duration;
    double ticketPrice;

    void displayFlightDetails() {
		System.out.println("***Flight Details***");
		
		System.out.println("Airline Name: "+airlineName);
		
		System.out.println("Source: "+source);
		
		System.out.println("Destination: "+destination);
		
		System.out.println("Duration:"+duration);
		
		System.out.println("Ticket Price: "+ticketPrice);
		
	}
    
    void setFlightDetails() {
    	Scanner sc = new Scanner(System.in);
    	
    	
    	System.out.println("Please enter flight details: airlineName, source, destination, dusration and ticket price");
    	this.airlineName = sc.next();
    	this.source = sc.next();
    	this.destination = sc.next();
    	this.duration = sc.next();
    	this.ticketPrice = sc.nextDouble();
//    	sc.close();
    }
    
    public Flight() {
    	System.out.println("Flight object created using zero contructor");
    }
    
    
    
    Flight(String airlineName, String source, String destination, String duration, double ticketPrice){
    	this.airlineName = airlineName;
    	this.source = source;
    	this.destination = destination;
    	this.duration = duration;
    	this.ticketPrice = ticketPrice;
    	System.out.println("Flight object created and initialized using parameterized constructor");
    }
    
    public String toString() {
        return "Flight [airlineName=" + airlineName + ", source=" + source + ", destination=" + destination + ", duration=" + duration + ", ticketPrice=" + ticketPrice + "]";
    }

	public static void main(String[] args) {
//		Flight flight = new Flight();
//		flight.setFlightDetails();
//		flight.displayFlightDetails();
//		
//		Flight f1 = new Flight();
//		f1.setFlightDetails();
//		f1.displayFlightDetails();
		Flight f2 = new Flight("Indigo","Mumbai","Dubai","2:30hrs",10000);
		System.out.println(f2);
	}
	         

}
