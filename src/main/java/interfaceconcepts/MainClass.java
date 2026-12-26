package interfaceconcepts;

public class MainClass {

    public static void main() {
        Payment payment = new UpiPayment();
        payment.makePayment(50.0);
    }
}
