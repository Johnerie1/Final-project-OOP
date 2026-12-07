// abstract class - we never create a plain Seat, only RegularSeat or VipSeat
public abstract class Seat implements Bookable {

    // encapsulation - fields are private, other classes use the getters
    private String number;
    private String type;
    private double basePrice;
    private boolean booked;

    public Seat(String number, String type, double basePrice) {
        this.number = number;
        this.type = type;
        this.basePrice = basePrice;
        this.booked = false;
    }

    // Getters
    public String getNumber() {
        return number;
    }

    public String getType() {
        return type;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public boolean isBooked() {
        return booked;
    }

    public String getStatus() {
        if (booked) {
            return "Booked";
        }
        return "Open";
    }

    // abstraction - each seat type decides its own price
    public abstract double getPrice();

    @Override
    public void book() {
        booked = true;
    }

    @Override
    public void cancel() {
        booked = false;
    }
}
