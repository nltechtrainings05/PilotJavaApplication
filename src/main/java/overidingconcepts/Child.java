package overidingconcepts;

public class Child extends Parent{

    @Override
    public int showAndAdd(int a, int b){
        System.out.println("In Child 1 Class");
        return a+b;
    }
}
