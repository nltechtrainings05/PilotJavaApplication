package exceptions;

import java.io.BufferedReader;

public class ExceptionMain {
    static void main() {
        try {
            int divideBy = 0;
            if(divideBy==0){
                throw new NLTechException("Divide by zero exception");
            }
            int result = 18 / divideBy;
        }catch(ArithmeticException e){
            System.out.println("Arithmetic Exception caught: Further processing not possible");
        } catch(Exception e){
            System.out.println("Exception caught: Further processing not possible");
        }
        System.out.println("Further processing");
    }
}
