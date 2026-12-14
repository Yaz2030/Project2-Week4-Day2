public class NonSubscribePassenger extends Passenger {
    private boolean discountCoupon;

    public NonSubscribePassenger(Car reservedCar) {
        super(reservedCar);
    }



    public void setDiscountCoupon(boolean discountCoupon) {
        this.discountCoupon = discountCoupon;
    }

    public boolean getDiscountCoupon() {
        return discountCoupon;
    }

    @Override
    public void reserve(Car car) {

        if (car.getMaxCapicity() == 0){
            throw new IllegalArgumentException("No seats available!");
        }

        //reserve
        if (getDiscountCoupon()){
           setTripCost(car.getFixedRoute().getTripPrice() - (car.getFixedRoute().getTripPrice() * 0.1));
        }else {
            setTripCost(car.getFixedRoute().getTripPrice());
        }

    }

    @Override
    public void displayInfo(){
        if (discountCoupon){
        System.out.println("\n==Non-Subscribe Passenger with coupon==");
        super.displayInfo();
        System.out.println("The origina trip price: " + getReservedCar().getFixedRoute().getTripPrice() );
            System.out.println("The trip price after use coupon: " + getTripCost() );
        }else {
            System.out.println("\n==Non-Subscribe Passenger without coupon==");
            super.displayInfo();
            System.out.println("The Trip price without coupon: " + getReservedCar().getFixedRoute().getTripPrice());
        }
    }
}
