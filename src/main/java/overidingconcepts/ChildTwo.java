package overidingconcepts;

public class ChildTwo extends Parent{

    @Override
    public int showAndAdd(int a, int b){
        System.out.println("In Child 2 Class");
        return a+b;
    }
}
