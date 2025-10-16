package flight;

public class Main {
    public static void main(String[] args) {
        System.out.println("WorldWanderer Flight Search System");

        FlightSearch search = new FlightSearch();

        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "economy", 2, 1, 0);
        System.out.println("Test Result: " + result);
    }
}