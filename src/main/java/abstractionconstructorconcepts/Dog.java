package abstractionconstructorconcepts;

public class Dog extends Animal{

    Dog(){
        System.out.println("Dog constructor called");
    }

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
