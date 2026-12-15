package Testing;
public class Testrunner {
    
    public static void main(String[] args) {
        
        //Comment out any tests which don't want to be run
        MovieTests.testViewMovies();
        MovieTests.testInvalidChoice();
        MovieTests.testBookTickets();
        MovieTests.testViewBookings();
        MovieTests.testNameValidation();
        // Print the test summary
        System.out.println("\nTest Summary:");
        System.out.println("Passed: " + MovieTests.passed);
        System.out.println("Failed: " + MovieTests.failed);
    }
}
