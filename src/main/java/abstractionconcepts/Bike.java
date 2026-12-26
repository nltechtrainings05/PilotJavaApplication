package abstractionconcepts;

public class Bike extends Vehicle{

    @Override
    void start() {
        System.out.println("Bike starts using a self-start button");
    }
}
