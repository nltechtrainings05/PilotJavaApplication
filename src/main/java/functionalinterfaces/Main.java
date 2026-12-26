package functionalinterfaces;

public class Main {
    static void main() {
        TestInterface testInterface = new TestInterface() {
            @Override
            public void displayInfo() {
                System.out.println("Welcome to NLTech Trainings");
            }
        };

        TestInterface testInterface2 = () -> System.out.println("Welcome to NLTech Trainings");


        testInterface.displayInfo();
        testInterface2.displayInfo();


//        StudentInterface studentInterface2 = i -> System.out.println("Welcome to NLTech Trainings " + i);
//
//        StudentInterface studentInterface3 = _ -> System.out.println("Welcome to NLTech Trainings ");
//
//        studentInterface2.displayInfo(101);

        StudentInterface studentInterface = (a, b) -> {
            System.out.println("Welcome to NLTech Trainings " + a + " " + b);
            return a + b;
        };

        System.out.println(studentInterface.displayInfo(101, 102));

    }
}
