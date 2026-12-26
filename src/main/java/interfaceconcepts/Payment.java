package interfaceconcepts;

public interface Payment {
    void makePayment(double amount);

    default void connectToBank(){
        System.out.println("We will connect to bank in future");
    }
}
