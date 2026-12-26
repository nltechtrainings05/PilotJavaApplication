package org.nltechtrainings;

import inheritanceconcepts.ScientificCalculator;
import objectclassconcepts.Test;
import overidingconcepts.Child;
import overidingconcepts.ChildTwo;
import overidingconcepts.Parent;

public class Main {
    public static void main() {

//        Main mainObj2;
//        mainObj2 = new Main();
        new Main().sum(5,6); // Anonymous Object

        ScientificCalculator scientificCalculator = new ScientificCalculator();
        scientificCalculator.sum(5,6);

//        Child child = new Child();
//        child.showAndAdd(4,5);

        Parent parent = new ChildTwo();
        //parent.showAndAdd(4,5);

        //"IS" "HAS"

        Test test = new Test("Lakshay", 15);
        System.out.println(test.toString());
        System.out.println(test.hashCode());
        System.out.println(test.equals(new Test("Lakshay", 15)));

    }

    public int sum(int a, int b){
        return a+b;
    }

    public double sum(int a, double b){
        return a+b;
    }
}
