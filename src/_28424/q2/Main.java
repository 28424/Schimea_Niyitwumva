package _28424.q2;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("28424 - FLIGHT BOOKING SYSTEM");
        System.out.println("=".repeat(50));

        System.out.print("Enter Entity ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Airport Name: ");
        String airportName = scanner.nextLine();
        System.out.print("Enter Airport Code (3 uppercase letters): ");
        String airportCode = scanner.nextLine();
        System.out.print("Enter Airport Location: ");
        String airportLocation = scanner.nextLine();

        System.out.print("Enter Airline Name: ");
        String airlineName = scanner.nextLine();
        System.out.print("Enter Airline Code (2-4 letters): ");
        String airlineCode = scanner.nextLine();
        System.out.print("Enter Contact Email: ");
        String contactEmail = scanner.nextLine();

        System.out.print("Enter Flight Number: ");
        String flightNumber = scanner.nextLine();
        System.out.print("Enter Departure: ");
        String departure = scanner.nextLine();
        System.out.print("Enter Destination: ");
        String destination = scanner.nextLine();
        System.out.print("Enter Base Fare: ");
        double baseFare = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter Pilot Name: ");
        String pilotName = scanner.nextLine();
        System.out.print("Enter License Number: ");
        String licenseNumber = scanner.nextLine();
        System.out.print("Enter Experience Years: ");
        int experienceYears = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Cabin Crew Name: ");
        String crewName = scanner.nextLine();
        System.out.print("Enter Role: ");
        String role = scanner.nextLine();
        System.out.print("Enter Shift (Day/Night): ");
        String shift = scanner.nextLine();

        System.out.print("Enter Passenger Name: ");
        String passengerName = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Enter Contact: ");
        String passengerContact = scanner.nextLine();

        System.out.print("Enter Booking Date (YYYY-MM-DD): ");
        String bookingDateStr = scanner.nextLine();
        LocalDate bookingDate = LocalDate.parse(bookingDateStr);
        System.out.print("Enter Seat Number: ");
        String seatNumber = scanner.nextLine();
        System.out.print("Enter Travel Class (Economy/Business/First): ");
        String travelClass = scanner.nextLine();

        System.out.print("Enter Payment Date (YYYY-MM-DD): ");
        String paymentDateStr = scanner.nextLine();
        LocalDate paymentDate = LocalDate.parse(paymentDateStr);
        System.out.print("Enter Payment Method: ");
        String paymentMethod = scanner.nextLine();
        System.out.print("Enter Amount Paid: ");
        double amountPaid = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter Ticket Number: ");
        String ticketNumber = scanner.nextLine();
        System.out.print("Enter Issue Date (YYYY-MM-DD): ");
        String issueDateStr = scanner.nextLine();
        LocalDate issueDate = LocalDate.parse(issueDateStr);

        LocalDate createdDate = LocalDate.now();
        LocalDate updatedDate = LocalDate.now();

        Ticket ticket = new Ticket(
                id, createdDate, updatedDate,
                airportName, airportCode, airportLocation,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, passengerContact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid,
                ticketNumber, issueDate
        );

        System.out.println("\n" + "=".repeat(50));
        System.out.println("INPUT SUMMARY");
        System.out.println("=".repeat(50));

        System.out.println("\n[Entity]");
        System.out.printf("ID: %d\n", id);

        System.out.println("\n[Airport]");
        System.out.printf("Name: %s\n", airportName);
        System.out.printf("Code: %s\n", airportCode);
        System.out.printf("Location: %s\n", airportLocation);

        System.out.println("\n[Airline]");
        System.out.printf("Name: %s\n", airlineName);
        System.out.printf("Code: %s\n", airlineCode);
        System.out.printf("Contact Email: %s\n", contactEmail);

        System.out.println("\n[Flight]");
        System.out.printf("Flight Number: %s\n", flightNumber);
        System.out.printf("Departure: %s\n", departure);
        System.out.printf("Destination: %s\n", destination);
        System.out.printf("Base Fare: %.2f\n", baseFare);

        System.out.println("\n[Pilot]");
        System.out.printf("Name: %s\n", pilotName);
        System.out.printf("License: %s\n", licenseNumber);
        System.out.printf("Experience Years: %d\n", experienceYears);

        System.out.println("\n[Cabin Crew]");
        System.out.printf("Name: %s\n", crewName);
        System.out.printf("Role: %s\n", role);
        System.out.printf("Shift: %s\n", shift);

        System.out.println("\n[Passenger]");
        System.out.printf("Name: %s\n", passengerName);
        System.out.printf("Age: %d\n", age);
        System.out.printf("Gender: %s\n", gender);
        System.out.printf("Contact: %s\n", passengerContact);

        System.out.println("\n[Booking]");
        System.out.printf("Booking Date: %s\n", bookingDate);
        System.out.printf("Seat Number: %s\n", seatNumber);
        System.out.printf("Class: %s\n", travelClass);

        System.out.println("\n[Payment]");
        System.out.printf("Payment Date: %s\n", paymentDate);
        System.out.printf("Method: %s\n", paymentMethod);
        System.out.printf("Amount Paid: %.2f\n", amountPaid);

        System.out.println("\n[Ticket]");
        System.out.printf("Ticket Number: %s\n", ticketNumber);
        System.out.printf("Issue Date: %s\n", issueDate);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("CALCULATING FARE...");
        System.out.println("=".repeat(50));

        ticket.calculateFare();

        scanner.close();
    }
}
