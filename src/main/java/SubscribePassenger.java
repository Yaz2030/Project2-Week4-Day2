public class SubscribePassenger extends Passenger{


    public SubscribePassenger() {
    }

    public SubscribePassenger(Car reservedCar) {
        super(reservedCar);
    }


    @Override
    public void reserve(Car car) {

        if (car.getMaxCapicity() == 0){
            throw new IllegalArgumentException("No seats available!");
        }
        setTripCost(car.getFixedRoute().getTripPrice() - (car.getFixedRoute().getTripPrice() * 0.5));
    }

    @Override
    public void displayInfo(){
        System.out.println("\n==Subscribe Passenger==");
        super.displayInfo();
        System.out.println("The origina trip price: " + getReservedCar().getFixedRoute().getTripPrice());
        System.out.println("The price for subscribes passengers: " + getTripCost());
    }
}
