package com.itvedant.flightmodeloop.polymorphism;


public class InternationalFlight extends Flight {

    double taxRate = 0.10;
    double visaFee = 2000;

    public InternationalFlight() {
        System.out.println("InternationalFlight object created using zero constructor");
    }
    
    @Override
    public double calculateFare() {

        System.out.println("Tax rate for International Flight is: " + taxRate * 100 + "%");

        System.out.println("Visa fee for International Flight is: " + visaFee);

        return baseFare + (baseFare * taxRate) + visaFee;

    }

    public static void main(String[] args) {

        InternationalFlight internationalFlight = new InternationalFlight();
       
        
        
    }
}



