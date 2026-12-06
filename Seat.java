public abstract class Seat{
   
    private String seatNumber;
    private String seatType;
    private double basePrice;
    private String status;

    //Constuctors

    public Seat(String seatNumber, String seatType, double basePrice, String status) {
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.basePrice = basePrice;
        this.status = "Open";
    }

    //getters

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getSeatType() {
        return seatType;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getStatus() {
        return status;
    }

    //setters

    protected void setStatus(String status) {
        this.status = status;
    }

    //display method

    public void displaySeatInfo() {
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Seat Type: " + seatType);
        System.out.println("Base Price: " + basePrice);
        System.out.println("Status: " + status);
    }

}