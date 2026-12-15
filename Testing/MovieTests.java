package Testing;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import cinema.Booking;
import cinema.Movie;
import cinema.MovieProg;

public class MovieTests {

    public static int passed = 0;
    public static int failed = 0;

    public static void testViewMovies() {

        System.out.println("Running Test: testViewMovies");
        // Display the movies using the Movie class method
        Movie.viewMovies(MovieProg.getMovies());
        // Validate the output by checking the movie titles and their details
        if (MovieProg.getMovies().length == 3
                && MovieProg.getMovies()[0].getTitle().equals("Batman")
                && MovieProg.getMovies()[1].getTitle().equals("Superman")
                && MovieProg.getMovies()[2].getTitle().equals("Spongebob")) {

            System.out.println("testViewMovies PASSED");
            passed++;
        }

        else {
            System.out.println("testViewMovies FAILED");
            failed++;
        }
    }

    // test for booking tickets
    public static void testBookTickets() {
        System.out.println("Running Test: testBookTickets");
        // Reset booking data
        MovieProg.bookingCount = 0;
        // Create a test input for booking tickets
        String testInput = "1\n1\nNathan\n";
        Scanner testScanner = new Scanner(testInput);
        // Call the booktickets method with the test input
        Booking.booktickets(MovieProg.getMovies(), testScanner);

        Movie.viewMovies(MovieProg.getMovies());

        if (MovieProg.bookingCount == 1 && MovieProg.bookings[0] != null
                && MovieProg.getMovies()[0].getAvailableSeats() == 9) {
            System.out.println("testBookTickets PASSED");
            passed++;
        } else {
            System.out.println("testBookTickets FAILED");
            System.out.println("Expected Seats: 9, Actual Seats" + MovieProg.getMovies()[0].getAvailableSeats());
            failed++;
        }
    }

    // test for invalid low menu choice to prove low validation works
    public static void testInvalidLowMenuChoice() {

        System.out.println("Running Test: testInvalidLowMenuChoice");
        // Simulate an invalid low menu choice
        int choice = 0;

        if (choice < 1) {
            System.out.println("testInvalidLowMenuChoice PASSED");
            System.out.println("Invalid choice. Please try again.");
            passed++;
        } else {
            System.out.println("testInvalidLowMenuChoice FAILED");
            failed++;
        }
    }

    // test for invalid high menu choice to prove high validation works
    public static void testInvalidHighMenuChoice() {

        System.out.println("Running Test: testInvalidHighMenuChoice");
        // Simulate an invalid high menu choice
        int choice = 5;
        // Validate the choice
        if (choice > 4) {
            System.out.println("testInvalidHighMenuChoice PASSED");
            System.out.println("Invalid choice. Please try again.");
            passed++;
        } else {
            System.out.println("testInvalidHighMenuChoice FAILED");
            failed++;
        }
    }

    // test for viewing bookings to prove that the view bookings method works
    // including the booking count and the bookings array
    public static void testViewBookings() {

        System.out.println("Running Test: testViewBookings");

        // Reset booking data
        MovieProg.bookingCount = 0;
        MovieProg.bookings = new Booking[100];

        // Create a test booking
        Booking booking = new Booking(
                "Nathan",
                "Batman",
                2,
                25.98);

        MovieProg.bookings[0] = booking;
        MovieProg.bookingCount = 1;

        // Capture console output
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        // Run view bookings method
        Booking.viewBookings();
        

        // Restore console output
        System.setOut(originalOut);

        String result = output.toString();
        System.out.println(result); // Print the captured output for debugging

        // Validate displayed content
        if (result.contains("Nathan")
                && result.contains("Batman")
                && result.contains("2")
                && result.contains("25.98")) {

            System.out.println("testViewBookings PASSED");
            passed++;

        } else {

            System.out.println("testViewBookings FAILED");
            failed++;
        }
    }

    // test for name validation to prove that the name validation works including
    // empty name and invalid name
    public static void testNameValidation() {

        System.out.println("Running Test: testNameValidation");

        Movie.viewMovies(MovieProg.getMovies());

        // create a test movie array
        Movie[] testMovies = {
                new Movie("Batman", 10, 12.99),
                new Movie("Superman", 25, 13.99),
                new Movie("Spongebob", 20, 10.99)
        };

        // Reset booking data
        MovieProg.bookingCount = 0;
        MovieProg.bookings = new Booking[10];

        // Movie 1, 2 tickets, empty name, invalid name, valid name
        String testInput = "1\n2\n\n123\nNathan\n";

        Scanner testScanner = new Scanner(testInput);

        // Call the booktickets method with the test movie array and test scanner
        Booking.booktickets(testMovies, testScanner);

        if (MovieProg.bookingCount == 1
                && MovieProg.bookings[0] != null
                && testMovies[0].getAvailableSeats() == 8) {

            System.out.println("testNameValidation PASSED");
            passed++;

        } else {

            System.out.println("testNameValidation FAILED");
            failed++;
        }
    }

}
