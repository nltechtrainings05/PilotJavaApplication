package streamsapis;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamMain {
    static void main() {
        List<Integer> numsList = Arrays.asList(4, 5, 7, 3, 2, 6);
        int sum =  0;
        for(int n:numsList){
            if(n%2==0){
                n = n*2;
                sum+=n;
            }
        }

        Stream<Integer> s1 = numsList.stream();
        Stream<Integer> s2 = s1.filter(n->n%2==0);
        Stream<Integer> s3 = s2.map(n->n*2);
        int result = s3.reduce(0, (c,e)->c+e);

        int result2 = numsList.stream()
                .filter(n->n%2==0)
                .map(n->n*2)
                .reduce(0, (c,e)->c+e);

        numsList.stream().filter(n->n%2==0)
                .sorted().forEach(n-> System.out.println(n));

        System.out.println(result);

        List<List<String>> employeesInDepartments = Arrays.asList(
                Arrays.asList("John", "Jane"),
                Arrays.asList("Alice", "Bob"),
                Arrays.asList("Charlie", "David")
        );

        employeesInDepartments.stream().
                flatMap(department -> department.stream())
                .forEach(employee -> System.out.println(employee));

        List<String> employeesList = employeesInDepartments.stream().
                        flatMap(department -> department.stream())
                .collect(Collectors.toList());

        System.out.println(employeesList);


//        for (int n:numsList) {
//            System.out.println(n);
//        }
//
//        numsList.forEach(n-> System.out.println(n));

        //Consumer<Integer> consumer = integer -> System.out.println(integer);

        //numsList.forEach(consumer);

        //System.out.println(sum);
    }
}
