package com.company.ThreadLearning;

import java.util.concurrent.CompletableFuture;

public class CompletableTest {
    public static void main(String[] args) {
        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(()->{
            System.out.println(" Task 1 by    "+Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return 42;
        });
        CompletableFuture<String> future2 = future1.thenApply(result -> {
            System.out.println(" Task 2 by    " + Thread.currentThread().getName());
            return "result =" + result * 2;
        });

        CompletableFuture<Void> combined = CompletableFuture.allOf(future1, CompletableFuture.supplyAsync(()->{
            System.out.println(" Task 3 by    "+Thread.currentThread().getName());
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "done";
        }));
        future2.exceptionally(ex->"Error"+ex.getMessage()).thenAccept(System.out::println);
        combined.join();
    }
}
