/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.cybershieldbookingtracker;

import java.util.*;

/**
 * CyberSheildBookingTracker- Main entry point for the app.
 *
 * Purpose: Allows CyberShield to manage security service bookings for clients
 * (e.g. banks, hospitals, small businesses) who need help securing their
 * sensitive information from malicious attacks.
 * 
 * How it works: Shows a console menu with 8 options and
 * delegates all booking logic to the Booking class. This class only handles user input
 * and menu navigation, not the booking calculations.
 * 
 * @author Angela Cebekulu
 * @since 2026-12-09
 * 
 */
public class CyberShieldBookingTracker {
    
    /**
     * Main method- Starts the app and keeps the menu running 
     * until the user chooses Exit(option 8)
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Holds all bookings created during the run
        List<Booking> bookings = new ArrayList<>();
        boolean exitMenu = false;

        //The while loop keep showing the menu until the user exits
        while (!exitMenu) {
            System.out.println("""
                               
                               ---- CYBERSHIELD BOOKING & RATE MENU ----
                               1. Create New Service Booking
                               2. Display All Bookings
                               3. View Services Offered
                               4. Add Service(s) to Existing Quote
                               5. Remove Service(s) from Existing Quote
                               6. Reschedule a Booking
                               7. Delete a Booking
                               8. Exit
                               """);

            System.out.print("Select an option (1-8): ");

            //The IF statement prevents the app from crashing if user types letters instead of a number.
            if (!sc.hasNextInt()) {
                System.out.println("Invalid selection. Please enter a number");
                sc.nextLine();
                continue;
            }

            int menuChoice = sc.nextInt();
            sc.nextLine();

            //Delegates each option to Booking - Main stays clean
            switch (menuChoice) {
                case 1:
                    Booking.createBooking(sc, bookings);
                    break;

                case 2:
                    Booking.displayAllBookings(bookings);
                    break;

                case 3:
                    Booking.displayServicesOffered();
                    break;

                case 4:
                    Booking.addServicesToExistingBooking(sc, bookings);
                    break;

                case 5:
                    Booking.removeServicesFromExistingBooking(sc, bookings);
                    break;

                case 6:
                    Booking.rescheduleBooking(sc, bookings);
                    break;

                case 7:
                    Booking.deleteBooking(sc, bookings);
                    break;

                case 8:
                    exitMenu = true;
                    System.out.println("Exiting CyberShield Booking & Rate Tracker. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid Selection. Please choose between option 1 to 8.");
                    break;
            }

        }
        //Frees up the scanner resource when the user is done.
        sc.close();
    }
}
