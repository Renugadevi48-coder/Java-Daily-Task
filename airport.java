class FlightManagement {

    private String name;
    private int flightNo;
    private String destination;
    private double ticketPrice;
    private double luggageWeight;

    public FlightManagement(String name, int flightNo,
            String destination, double ticketPrice,
            double luggageWeight) {

        this.name = name;
        this.flightNo = flightNo;
        this.destination = destination;
        this.ticketPrice = ticketPrice;
        this.luggageWeight = luggageWeight;
    }

    void displayDetails() {

        System.out.println("FLIGHT MANAGEMENT");

        System.out.println("Name: " + name);
        System.out.println("Flight No: " + flightNo);
        System.out.println("Destination: " + destination);
        System.out.println("Ticket Price: " + ticketPrice);

        if (luggageWeight <= 15) {

            System.out.println("Luggage Weight: " + luggageWeight);

        } else {

            int extraLuggageWeight = (int)(luggageWeight - 15);
            int extraCharge = extraLuggageWeight * 100;

            System.out.println("Extra Luggage Weight: " + extraLuggageWeight);
            System.out.println("Extra Luggage Charge: " + extraCharge);
            System.out.println("Luggage Weight: " + luggageWeight);
        }
    }
}

// Separate class
public class Flight {

    public static void main(String[] args) {

        FlightManagement flight = new FlightManagement(
            "Bhuvana", 101, "Chennai", 2500, 20
        );

        flight.displayDetails();
    }
}