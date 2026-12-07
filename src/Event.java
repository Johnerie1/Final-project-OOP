public class Event {

    private String name;
    private String date;
    private String time;
    private Seat[] seats;

    public Event(String name, String date, String time, Seat[] seats) {
        this.name = name;
        this.date = date;
        this.time = time;
        this.seats = seats;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public Seat[] getSeats() {
        return seats;
    }

    // returns null if there is no seat with that number
    public Seat findSeat(String number) {
        for (Seat seat : seats) {
            if (seat.getNumber().equals(number)) {
                return seat;
            }
        }
        return null;
    }
}
