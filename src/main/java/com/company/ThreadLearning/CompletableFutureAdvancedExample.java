package com.company.ThreadLearning;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureAdvancedExample {
    public static void main(String[] args) {
        // 任务1：异步计算数字
        // 原理：supplyAsync在默认ForkJoinPool执行，异步返回结果
        CompletableFuture<Integer> task1 = CompletableFuture.supplyAsync(() -> {
            System.out.println("Task 1 by " + Thread.currentThread().getName());
            try { Thread.sleep(1000); } catch (InterruptedException e) { /* 忽略 */ }
            return 42;
        });

        // 任务2：基于任务1结果再异步计算
        // 原理：thenCompose串行异步任务，接收上个任务结果
        CompletableFuture<Integer> task2 = task1.thenCompose(result -> 
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Task 2 by " + Thread.currentThread().getName());
                try { Thread.sleep(500); } catch (InterruptedException e) { /* 忽略 */ }
                return result * 2;
            })
        );

        // 任务3：独立异步任务
        // 原理：supplyAsync并行执行，不依赖其他任务
        CompletableFuture<String> task3 = CompletableFuture.supplyAsync(() -> {
            System.out.println("Task 3 by " + Thread.currentThread().getName());
            try { Thread.sleep(700); } catch (InterruptedException e) { /* 忽略 */ }
            if (true) throw new RuntimeException("Task 3 failed");
            return "Task 3 done";
        });

        // 合并任务2和任务3结果
        // 原理：thenCombine等待两个任务完成，合并结果
        CompletableFuture<String> combined = task2.thenCombine(
            task3.handle((result, ex) -> ex != null ? "Fallback: " + ex.getMessage() : result), // 异常处理
            (t2Result, t3Result) -> "Combined: Task2=" + t2Result + ", Task3=" + t3Result
        );

        // 任务完成后执行
        // 原理：runAfterBoth在任务2和3完成后执行，无返回值
        task2.runAfterBoth(task3, () -> 
            System.out.println("Both tasks completed")
        );

        // 输出最终结果
        // 原理：thenAccept处理最终结果，异步执行
        combined.thenAccept(System.out::println)
                .exceptionally(ex -> {
                    System.out.println("Error: " + ex.getMessage());
                    return null;
                });

        // 等待所有任务完成
        // 原理：join阻塞主线程直到任务完成
        CompletableFuture.allOf(task2, task3, combined).join();
    }
}