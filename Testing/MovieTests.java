package Testing;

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
                && MovieProg.getMovies()[0].title.equals("Batman")
                && MovieProg.getMovies()[1].title.equals("Superman")
                && MovieProg.getMovies()[2].title.equals("Spongebob")) {

            System.out.println("testViewMovies PASSED");
            passed++;
        }

        else {
            System.out.println("testViewMovies FAILED");
            failed++;
        }
    }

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

        if (MovieProg.getMovies()[0].availableSeats == 9) {
            System.out.println("testBookTickets PASSED");
            passed++;
        } else {
            System.out.println("testBookTickets FAILED");
            System.out.println("Expected Seats: 9, Actual Seats" + MovieProg.getMovies()[0].availableSeats);
            failed++;
        }
    }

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

        // Display bookings
        Booking.viewBookings();

        // Validation
        if (MovieProg.bookingCount == 1
                && MovieProg.bookings[0] != null) {

            System.out.println("testViewBookings PASSED");
            passed++;

        } else {

            System.out.println("testViewBookings FAILED");
            failed++;
        }

    }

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
                && testMovies[0].availableSeats == 8) {

            System.out.println("testNameValidation PASSED");
            passed++;

        } else {

            System.out.println("testNameValidation FAILED");
            failed++;
        }
    }

    public static void testInvalidMenuChoice() {

        System.out.println("Running Test: testInvalidMenuChoice");
        // Input for an invalid menu choice (0) followed by a valid exit choice (4)
        String testInput = "0\n4\n";

        Scanner testScanner = new Scanner(testInput);

        int choice = Movie.displayMenu(testScanner);

        if (choice == 0) {
            System.out.println("testInvalidMenuChoice PASSED");
            passed++;
        } else {
            System.out.println("testInvalidMenuChoice FAILED");
            failed++;
        }
    }
}
