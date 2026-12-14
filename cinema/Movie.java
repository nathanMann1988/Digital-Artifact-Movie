package cinema;
import java.util.Scanner;

public class Movie {

    private int availableSeats;
    private String title;
    private double ticketPrice;

    // Constructor
    public Movie(String title, int availableSeats, double ticketPrice) {
        this.title = title;
        this.availableSeats = availableSeats;
        this.ticketPrice = ticketPrice;
    }

    public String getTitle() {
        return title;
    }
    public int getAvailableSeats() {
        return availableSeats;
    }
    public double getTicketPrice() {
        return ticketPrice;
    }
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    // Method to display menu
    public static int displayMenu(Scanner userinput) {
        //Scanner userinput = new Scanner(System.in);

        System.out.println("==========Cinema Booking=========");
        System.out.println("1 - View Movies");
        System.out.println("2 - Book Tickets");
        System.out.println("3 - View Bookings");
        System.out.println("4 - Cancel Booking");
        System.out.println("5 - Exit");

        System.out.println("Enter Choice: ");
        int userchoice = userinput.nextInt();
        userinput.nextLine();

        //userinput.close();
        return userchoice;

    }

    // Method to view available movies
    public static void viewMovies(Movie[] movies) {

        System.out.println("=====Available Movies=====");

        for (int i = 0; i < movies.length; i++) {
            System.out.println((i + 1) + "." + movies[i].getTitle());
            System.out.println("Seats Available: " + movies[i].getAvailableSeats());
            System.out.println("Ticket Price: " + movies[i].getTicketPrice());
            System.out.println();
        }

    }
    

}
