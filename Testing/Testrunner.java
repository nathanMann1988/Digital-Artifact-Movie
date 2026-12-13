package Testing;
public class Testrunner {
    
    public static void main(String[] args) {
        MovieTests.testViewMovies();
        MovieTests.testInvalidLowMenuChoice();
        MovieTests.testInvalidHighMenuChoice();
        MovieTests.testBookTickets();
        MovieTests.testViewBookings();
        MovieTests.testNameValidation();

        System.out.println("\nTest Summary:");
        System.out.println("Passed: " + MovieTests.passed);
        System.out.println("Failed: " + MovieTests.failed);
    }
}
