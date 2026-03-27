
class BoardingPass {


    private String seatNumber;
    private String gate;


    public BoardingPass(String seatNumber, String gate) {
        this.seatNumber = seatNumber;
        this.gate       = gate;
    }


    public String toString() {
        return "Seat: " + seatNumber + " | Gate: " + gate;
    }
}


class Flight {

    private String       flightID;
    private String       destination;
    private BoardingPass boardingPass;

    public Flight(String flightID, String destination,
                  String seatNumber, String gate) {
        this.flightID     = flightID;
        this.destination  = destination;
        this.boardingPass = new BoardingPass(seatNumber, gate);
    }

    public String toString() {
        return "Flight " + flightID
             + " to " + destination
             + " | " + boardingPass;
    }
}


public class P1 {

    public static void main(String[] args) {


        Flight flight1 = new Flight("TK405", "Gulistan", "12A", "B3");
        Flight flight2 = new Flight("UA101", "New York",  "7C",  "A9");

        System.out.println("=== Booked Flights ===");
        System.out.println(flight1);
        System.out.println(flight2);

    }
}
