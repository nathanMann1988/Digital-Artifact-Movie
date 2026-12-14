package cinema;
import java.util.Scanner;

public class MovieProg {
    //array of movies
    static Movie[] movies = {
            new Movie("Batman", 10, 12.99),
            new Movie("Superman", 25, 13.99),
            new Movie("Spongebob", 20, 10.99)
    };

    //array for storing bookings
    public static Booking[] bookings = new Booking[100];
    public static int bookingCount = 0;

    public static Movie[] getMovies() {
        return movies;
    }

    public static void main(String[] args) {
        // Create a scanner object to read user input
        Scanner userinput = new Scanner(System.in);
        int choice;

        do {

            choice = Movie.displayMenu(userinput);

            switch (choice) {
                case 1:
                    Movie.viewMovies(movies);
                    break;
                case 2:
                    Booking.booktickets(movies, userinput);
                    break;
                case 3:
                    Booking.viewBookings();
                    break;
                case 4:
                    Booking.cancelBooking(movies, userinput);
                    break;
                case 5:
                    System.out.println("Thank you for visiting. Goodbye");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);
    }
}
