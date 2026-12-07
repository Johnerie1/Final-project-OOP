public class VipSeat extends Seat {

    private static final double VIP_SURCHARGE = 150.00;

    public VipSeat(String number, double basePrice) {
        super(number, "VIP", basePrice);
    }

    // VIP adds its own surcharge on top of the base price
    @Override
    public double getPrice() {
        return getBasePrice() + VIP_SURCHARGE;
    }
}
