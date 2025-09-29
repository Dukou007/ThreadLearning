package com.company.ThreadLearning;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {
    public static void main(String[] args) {
        // 异步任务1：计算数字
        // 原理：supplyAsync创建异步任务，线程池执行
        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> {
            System.out.println("Task 1 by " + Thread.currentThread().getName());
            try { Thread.sleep(1000); } catch (InterruptedException e) { /* 忽略 */ }
            return 42;
        });

        // 异步任务2：基于任务1结果处理
        // 原理：thenApply链式处理，异步转换结果
        CompletableFuture<String> future2 = future1.thenApply(result -> {
            System.out.println("Task 2 by " + Thread.currentThread().getName());
            return "Result: " + result * 2;
        });

        // 组合任务：并行执行两个任务
        // 原理：allOf等待所有任务完成
        CompletableFuture<Void> combined = CompletableFuture.allOf(
            future1,
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Task 3 by " + Thread.currentThread().getName());
                try { Thread.sleep(500); } catch (InterruptedException e) { /* 忽略 */ }
                return "Done";
            })
        );

        // 异常处理
        // 原理：exceptionally捕获异常，返回默认值
        future2.exceptionally(ex -> "Error: " + ex.getMessage())
               .thenAccept(System.out::println); // 输出最终结果

        // 等待完成
        combined.join();
    }
}