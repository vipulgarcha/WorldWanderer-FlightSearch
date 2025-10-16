package flight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FlightSearchTest {

    @Test
    void testValidSearch1() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "economy", 2, 1, 0);
        assertTrue(result);
        assertEquals("05/11/2025", search.getDepartureDate());
        assertEquals("syd", search.getDepartureAirportCode());
        assertEquals("mel", search.getDestinationAirportCode());
    }

    @Test
    void testValidSearch2() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("08/11/2025", "lax", false, "18/11/2025", "cdg", "business", 1, 0, 0);
        assertTrue(result);
        assertEquals("08/11/2025", search.getDepartureDate());
        assertEquals("lax", search.getDepartureAirportCode());
    }

    @Test
    void testValidSearch3() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("12/11/2025", "del", false, "20/11/2025", "pvg", "premium economy", 2, 2, 1);
        assertTrue(result);
        assertEquals("12/11/2025", search.getDepartureDate());
        assertEquals("del", search.getDepartureAirportCode());
    }

    @Test
    void testValidSearch4() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("15/11/2025", "doh", false, "22/11/2025", "syd", "first", 4, 0, 0);
        assertTrue(result);
        assertEquals("15/11/2025", search.getDepartureDate());
        assertEquals("doh", search.getDepartureAirportCode());
    }

    @Test
    void testZeroPassengers() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "economy", 0, 0, 0);
        assertFalse(result);
        assertNull(search.getDepartureDate());
        assertNull(search.getDepartureAirportCode());
    }

    @Test
    void testEmergencyRowEconomyClass() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", true, "10/11/2025", "mel", "economy", 2, 0, 0);
        assertTrue(result);
        assertTrue(search.isEmergencyRowSeating());
        assertEquals("economy", search.getSeatingClass());
    }

    @Test
    void testEmergencyRowBusinessClass() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", true, "10/11/2025", "mel", "business", 2, 0, 0);
        assertFalse(result);
        assertFalse(search.isEmergencyRowSeating());
        assertNull(search.getSeatingClass());
    }

    @Test
    void testTenPassengers() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "economy", 4, 4, 2);
        assertFalse(result);
        assertNull(search.getDepartureDate());
    }

    @Test
    void testOnePassengerMin() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "economy", 1, 0, 0);
        assertTrue(result);
        assertEquals(1, search.getAdultPassengerCount());
    }

    @Test
    void testNinePassengersMax() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "economy", 3, 3, 3);
        assertTrue(result);
        assertEquals(3, search.getAdultPassengerCount());
        assertEquals(3, search.getChildPassengerCount());
        assertEquals(3, search.getInfantPassengerCount());
    }

    @Test
    void testChildrenInEmergencyRow() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", true, "10/11/2025", "mel", "economy", 1, 1, 0);
        assertFalse(result);
        assertNull(search.getDepartureDate());
    }

    @Test
    void testChildrenInFirstClass() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "first", 1, 1, 0);
        assertFalse(result);
        assertNull(search.getSeatingClass());
    }

    @Test
    void testInfantsInEmergencyRow() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", true, "10/11/2025", "mel", "economy", 1, 0, 1);
        assertFalse(result);
        assertNull(search.getDepartureDate());
    }

    @Test
    void testInfantsInBusinessClass() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "business", 1, 0, 1);
        assertFalse(result);
        assertNull(search.getSeatingClass());
    }

    @Test
    void testThreeChildrenOneAdult() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "economy", 1, 3, 0);
        assertFalse(result);
        assertNull(search.getDepartureDate());
    }

    @Test
    void testTwoInfantsOneAdult() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "economy", 1, 0, 2);
        assertFalse(result);
        assertNull(search.getDepartureDate());
    }

    @Test
    void testPastDate() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("10/10/2025", "syd", false, "15/10/2025", "mel", "economy", 2, 1, 0);
        assertFalse(result);
        assertNull(search.getDepartureDate());
    }

    @Test
    void testInvalidDateFormat() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("32/13/2025", "syd", false, "10/11/2025", "mel", "economy", 2, 1, 0);
        assertFalse(result);
        assertNull(search.getDepartureDate());
    }

    @Test
    void testReturnBeforeDeparture() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("10/11/2025", "syd", false, "05/11/2025", "mel", "economy", 2, 1, 0);
        assertFalse(result);
        assertNull(search.getDepartureDate());
    }

    @Test
    void testInvalidSeatingClass() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "mel", "luxury", 2, 1, 0);
        assertFalse(result);
        assertNull(search.getSeatingClass());
    }

    @Test
    void testInvalidDepartureAirport() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "xyz", false, "10/11/2025", "mel", "economy", 2, 1, 0);
        assertFalse(result);
        assertNull(search.getDepartureAirportCode());
    }

    @Test
    void testInvalidDestinationAirport() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "abc", "economy", 2, 1, 0);
        assertFalse(result);
        assertNull(search.getDestinationAirportCode());
    }

    @Test
    void testSameAirport() {
        FlightSearch search = new FlightSearch();
        boolean result = search.runFlightSearch("05/11/2025", "syd", false, "10/11/2025", "syd", "economy", 2, 1, 0);
        assertFalse(result);
        assertNull(search.getDepartureDate());
    }
}