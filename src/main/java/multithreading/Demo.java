package multithreading;

import java.util.Date;

public class Demo {
    static void main() throws InterruptedException {
//        AClass aClass = new AClass();
//        BClass bClass = new BClass();
//
//        Date startDate = new Date();
//        aClass.start();
//        Thread.sleep(10);
//        bClass.start();
//        Date endDate = new Date();
//        System.out.println(endDate.getTime()- startDate.getTime());

//        Runnable object1 = () -> {
//                for(int i=1;i <=100;i++){
//                    System.out.println("Hi");
//                }
//        };
//
//        Runnable object2 = new CClass();
//
//        Thread t1 = new Thread(object1);
//        Thread t2 = new Thread(object2);
//        t1.start();
//        Thread.sleep(10);
//        t2.start();

        Counter counterObject = new Counter();
        
        Runnable obj1 = () -> {
            for(int i=1; i<=10000; i++){
                counterObject.increment();
            }
        };

        Runnable obj2 = () -> {
            for(int i=1; i<=10000; i++){
                counterObject.increment();
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(counterObject.count);
    }
}
