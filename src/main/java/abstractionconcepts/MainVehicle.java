package abstractionconcepts;

import interfaceconcepts.Payment;
import interfaceconcepts.UpiPayment;

public class MainVehicle {

    public static void main() {
        Vehicle car = new Car();
        Vehicle bike = new Bike();

        car.start();
        bike.start();
    }
}
