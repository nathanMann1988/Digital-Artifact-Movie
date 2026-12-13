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

        Movie.viewMovies(MovieProg.getMovies());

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
        String testInput = "1\n1\nNathan\n";
        Scanner testScanner = new Scanner(testInput);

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

        int choice = 2;

        if (choice < 1 || choice > 4) {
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

        int choice = 4;

        if (choice < 1 || choice > 4) {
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
}
