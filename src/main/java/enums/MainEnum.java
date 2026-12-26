package enums;

public class MainEnum {
    static void main() {
        CarCategory cc = CarCategory.Hatchback;

        switch(cc){
            case Hatchback:
                System.out.println("Hatchback");
                break;
            default:
                System.out.println("Suv");
                break;
        }

        Laptop laptop = Laptop.MacBook;
        System.out.println(laptop.getPrice());

        Laptop laptop2 = Laptop.Lenovo;
        System.out.println(laptop2.getPrice());
    }
}
