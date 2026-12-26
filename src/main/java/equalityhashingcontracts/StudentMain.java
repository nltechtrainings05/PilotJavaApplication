package equalityhashingcontracts;

public class StudentMain {
    static void main() {
        Student student1 = new Student(101, "Arun");
        Student student2 = new Student(101, "Ajay");

        System.out.println(student1.equals(student2));
        System.out.println(student1.hashCode());
        System.out.println(student1.hashCode());
    }
}
