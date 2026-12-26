package interfaceconcepts;

public class UpiPayment implements Payment{

    @Override
    public void makePayment(double amount) {
        System.out.println("Paid using UPI: " +amount);
    }
}
