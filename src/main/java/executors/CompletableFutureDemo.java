package executors;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {
    static void main() {
        CompletableFuture<String> customerFuture =
                CompletableFuture.supplyAsync(() -> {
                    return "Rahul";
                });

        CompletableFuture<String> orderFuture =
                CompletableFuture.supplyAsync(() -> {
                    return "Order #101";
                });

        CompletableFuture<String> result = customerFuture.thenCombine(
                orderFuture,
                (customer, order) -> customer + " placed " + order);

        System.out.println(result.join());
    }
}
