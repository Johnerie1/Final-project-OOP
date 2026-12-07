public class RegularSeat extends Seat {

    public RegularSeat(String number, double basePrice) {
        super(number, "Regular", basePrice);
    }

    // base price for reg seats, no extra charge
    @Override
    public double getPrice() {
        return getBasePrice();
    }
}
