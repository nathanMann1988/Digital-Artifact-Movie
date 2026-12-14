package cinema;
import java.util.Scanner;

public class Booking {
    private String customerName;
    private String movieTitle;
    private int ticketsBooked;
    private double totalCost;

    // Constructor
    public Booking(String customerName, String movieTitle, int ticketsBooked, double totalCost) {
        this.customerName = customerName;
        this.movieTitle = movieTitle;
        this.ticketsBooked = ticketsBooked;
        this.totalCost = totalCost;
    }

    // Method to display booking details
    public void displayBooking() {
        System.out.println("Customer: " + customerName);
        System.out.println("Movie: " + movieTitle);
        System.out.println("Tickets: " + ticketsBooked);
        System.out.println("Total Cost: £" + totalCost);
    }

    // Method to book tickets for a movie
    public static void booktickets(Movie[] movies, Scanner userinput) {

        System.out.println("=====Available Movies=====");
        for (int i = 0; i < movies.length; i++) {
            System.out.println((i + 1) + "." + movies[i].getTitle());
            System.out.println("Seats Available: " + movies[i].getAvailableSeats());
            System.out.println("Ticket Price: " + movies[i].getTicketPrice());
            System.out.println();
        }

        System.out.println("Enter the number of the movie you want to book tickets for: ");
        int movieChoice = userinput.nextInt();
        userinput.nextLine();

        if (movieChoice < 1 || movieChoice > movies.length) {
            System.out.println("Invalid choice. Please try again.");
            return;
        }
        // Get the selected movie
        Movie selectedMovie = movies[movieChoice - 1];
        // Check if there are available seats for the selected movie
        if (selectedMovie.getAvailableSeats() <= 0) {
            System.out.println("Sorry, no seats available for " + selectedMovie.getTitle());
            return;
        }
        System.out.println("Enter the number of tickets you want to book: ");
        int ticketsToBook = userinput.nextInt();
        userinput.nextLine();

        if (ticketsToBook <= 0 || ticketsToBook > selectedMovie.getAvailableSeats()) {
            System.out.println("Invalid number of tickets. Please try again.");
            return;
        }
        // reduce the available seats for the selected movie
        selectedMovie.setAvailableSeats(selectedMovie.getAvailableSeats() - ticketsToBook);
        // calculate the total cost of the booking
        double totalCost = ticketsToBook * selectedMovie.getTicketPrice();

        // prompt the user to enter their name for the booking
        System.out.println("Enter your name: ");
        String customerName = userinput.nextLine();
        
        while (customerName.isEmpty()) {
            System.out.println("Name cannot be empty. Please try again.");
            customerName = userinput.nextLine();
        }
        while (!customerName.matches("[a-zA-Z ]+")) {
            System.out.println("Name can only contain letters and spaces. Please try again.");
            customerName = userinput.nextLine();
        }

        // Create a new booking and add it to the bookings array
        Booking booking = new Booking(customerName, selectedMovie.getTitle(), ticketsToBook, totalCost);
        MovieProg.bookings[MovieProg.bookingCount] = booking;
        MovieProg.bookingCount++;

        System.out.println("Successfully booked " + ticketsToBook + " tickets for " + selectedMovie.getTitle());
        System.out.println("Total cost: £" + totalCost);

    }

    // Method to view all bookings
    public static void viewBookings() {

        if (MovieProg.bookingCount == 0) {
            System.out.println("No bookings found.");
            return;
        }

        for (int i = 0; i < MovieProg.bookingCount; i++) {
            MovieProg.bookings[i].displayBooking();
            System.out.println();
        }
    }

    public static void cancelBooking(Movie[] movies, Scanner userinput) {
        if (MovieProg.bookingCount == 0) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("Enter Customer name to cancel booking:");
        String name = userinput.nextLine();

        for(int i = 0; i< MovieProg.bookingCount; i++){
            if(MovieProg.bookings[i].customerName.equalsIgnoreCase(name)){
                // Increase the available seats for the movie
                for(int j = 0; j < movies.length; j++){
                    if(movies[j].getTitle().equalsIgnoreCase(MovieProg.bookings[i].movieTitle)){
                        movies[j].setAvailableSeats(movies[j].getAvailableSeats() + MovieProg.bookings[i].ticketsBooked);
                        break;
                    }
                }
                // Remove the booking from the array
                for(int k = i; k < MovieProg.bookingCount - 1; k++){
                    MovieProg.bookings[k] = MovieProg.bookings[k + 1];
                }
                // Decrease the booking count and set the last booking to null
                MovieProg.bookings[MovieProg.bookingCount - 1] = null;
                MovieProg.bookingCount--;
                System.out.println("Booking cancelled successfully.");
                return;
            }
        }
        System.out.println("No booking found.");
    }

}
