package interfaceconcepts;

public class CreditCardPayment implements Payment{

    @Override
    public void makePayment(double amount) {
        System.out.println("Paid using Credit Card: " + amount);
    }
}
