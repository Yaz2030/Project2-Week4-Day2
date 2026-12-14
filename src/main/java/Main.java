import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){

        Route trip1 = new Route("Alyarmok", "Tuwaiq Academy", 36.7);
        Route trip2 = new Route("Tuwaiq Academy", "Alyarmok", 36.7);

        Car car1 = new Car(trip1);
        car1.setCode("AAA 111");
        car1.setMaxCapicity(3);

        Car car2 = new Car(trip2);
        car2.setCode("BBV 504");
        car2.setMaxCapicity(1);

        Car car3 = new Car(trip2);
        car3.setCode("ABC 123");
        car3.setMaxCapicity(1);

        Car car4 = new Car(trip2);
        car4.setCode("SBB 1015");
        car4.setMaxCapicity(0);


        //passengers objects
        NonSubscribePassenger nonSubscribePassenger = new NonSubscribePassenger(car1);
        NonSubscribePassenger nonSubscribePassengerWithoutCoupon = new NonSubscribePassenger(car2);
        SubscribePassenger subscribePassenger = new SubscribePassenger(car3);
        SubscribePassenger fullCar = new SubscribePassenger(car4);

        List<Passenger> passengers = new ArrayList<>();


        //with coupon
        nonSubscribePassenger.setName("Yazeed");
        nonSubscribePassenger.setID("55");
        nonSubscribePassenger.setDiscountCoupon(true);
        nonSubscribePassenger.reserve(car1);
        passengers.add(nonSubscribePassenger);

        //without coupon
        nonSubscribePassengerWithoutCoupon.setName("Ahmad");
        nonSubscribePassengerWithoutCoupon.setID("77");
        nonSubscribePassengerWithoutCoupon.setDiscountCoupon(false);
        nonSubscribePassengerWithoutCoupon.reserve(car2);
        passengers.add(nonSubscribePassengerWithoutCoupon);


        //subscribe passenger
        subscribePassenger.setName("Ali");
        subscribePassenger.setID("1");
        subscribePassenger.reserve(car3);
        passengers.add(subscribePassenger);


        //zero capacity

        //here the exception who object want reserve a car but there is not available seat
        try {
            fullCar.setName("Mohammad");
            fullCar.setID("0999");
            fullCar.reserve(car4);
            passengers.add(fullCar);

        }catch (IllegalArgumentException e){
            System.out.println("No seats available!");

        }




        //display the list of passengers
        for (Passenger passenger : passengers){
            passenger.displayInfo();
            System.out.println("\n-------------------\n");
        }



    }
}
