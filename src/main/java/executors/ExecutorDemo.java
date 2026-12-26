package executors;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorDemo {
    static void main() throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

//        executorService.submit(() -> {
//            for(int i=1;i <=10;i++){
//                System.out.println("Hi");
//            }
//        });

        Callable<Integer> task = () -> {
           Thread.sleep(100);
           return 100 +200;
        };

//        Future<Integer> future = executorService.submit(task);
//        Integer result = future.get();
//        System.out.println(result);

        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            System.out.println("Sending email to customer");
        });

        System.out.println("I should be printed first");

        future.join();
        executorService.shutdown();
    }
}
