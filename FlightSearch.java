package flight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class FlightSearch {
    private String departureDate;
    private String departureAirportCode;
    private boolean emergencyRowSeating;
    private String returnDate;
    private String destinationAirportCode;
    private String seatingClass;
    private int adultPassengerCount;
    private int childPassengerCount;
    private int infantPassengerCount;

    public boolean runFlightSearch(String departureDate, String departureAirportCode, boolean emergencyRowSeating,
                                   String returnDate, String destinationAirportCode, String seatingClass,
                                   int adultPassengerCount, int childPassengerCount, int infantPassengerCount) {

        resetAttributes();

        int totalPassengers = adultPassengerCount + childPassengerCount + infantPassengerCount;
        if (totalPassengers < 1 || totalPassengers > 9) {
            return false;
        }

        if (childPassengerCount > 0 && (emergencyRowSeating || "first".equals(seatingClass))) {
            return false;
        }

        if (infantPassengerCount > 0 && (emergencyRowSeating || "business".equals(seatingClass))) {
            return false;
        }

        if (childPassengerCount > adultPassengerCount * 2) {
            return false;
        }

        if (infantPassengerCount > adultPassengerCount) {
            return false;
        }

        if (!isValidDate(departureDate) || !isValidDate(returnDate)) {
            return false;
        }

        if (isPastDate(departureDate)) {
            return false;
        }

        if (!isReturnAfterDeparture(departureDate, returnDate)) {
            return false;
        }

        if (!isValidSeatingClass(seatingClass)) {
            return false;
        }

        if (emergencyRowSeating && !"economy".equals(seatingClass)) {
            return false;
        }

        if (!isValidAirport(departureAirportCode) || !isValidAirport(destinationAirportCode)) {
            return false;
        }

        if (departureAirportCode.equals(destinationAirportCode)) {
            return false;
        }

        initializeAttributes(departureDate, departureAirportCode, emergencyRowSeating,
                returnDate, destinationAirportCode, seatingClass,
                adultPassengerCount, childPassengerCount, infantPassengerCount);

        return true;
    }

    public String getDepartureDate() { return departureDate; }
    public String getDepartureAirportCode() { return departureAirportCode; }
    public boolean isEmergencyRowSeating() { return emergencyRowSeating; }
    public String getReturnDate() { return returnDate; }
    public String getDestinationAirportCode() { return destinationAirportCode; }
    public String getSeatingClass() { return seatingClass; }
    public int getAdultPassengerCount() { return adultPassengerCount; }
    public int getChildPassengerCount() { return childPassengerCount; }
    public int getInfantPassengerCount() { return infantPassengerCount; }

    private boolean isValidDate(String date) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate.parse(date, formatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private boolean isPastDate(String date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate inputDate = LocalDate.parse(date, formatter);
        return inputDate.isBefore(LocalDate.now());
    }

    private boolean isReturnAfterDeparture(String departureDate, String returnDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate depDate = LocalDate.parse(departureDate, formatter);
        LocalDate retDate = LocalDate.parse(returnDate, formatter);
        return retDate.isAfter(depDate);
    }

    private boolean isValidSeatingClass(String seatingClass) {
        return seatingClass.equals("economy") || seatingClass.equals("premium economy") ||
                seatingClass.equals("business") || seatingClass.equals("first");
    }

    private boolean isValidAirport(String airportCode) {
        String[] validAirports = {"syd", "mel", "lax", "cdg", "del", "pvg", "doh"};
        for (String airport : validAirports) {
            if (airport.equals(airportCode)) {
                return true;
            }
        }
        return false;
    }

    private void resetAttributes() {
        this.departureDate = null;
        this.departureAirportCode = null;
        this.emergencyRowSeating = false;
        this.returnDate = null;
        this.destinationAirportCode = null;
        this.seatingClass = null;
        this.adultPassengerCount = 0;
        this.childPassengerCount = 0;
        this.infantPassengerCount = 0;
    }

    private void initializeAttributes(String departureDate, String departureAirportCode, boolean emergencyRowSeating,
                                      String returnDate, String destinationAirportCode, String seatingClass,
                                      int adultPassengerCount, int childPassengerCount, int infantPassengerCount) {
        this.departureDate = departureDate;
        this.departureAirportCode = departureAirportCode;
        this.emergencyRowSeating = emergencyRowSeating;
        this.returnDate = returnDate;
        this.destinationAirportCode = destinationAirportCode;
        this.seatingClass = seatingClass;
        this.adultPassengerCount = adultPassengerCount;
        this.childPassengerCount = childPassengerCount;
        this.infantPassengerCount = infantPassengerCount;
    }
}