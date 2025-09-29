package com.company.ThreadLearning;

import java.util.concurrent.*;

public class RejectionPolicyExample {
    public static void main(String[] args) {
        // 自定义拒绝策略
        RejectedExecutionHandler customHandler = (runnable, executor) -> {
            // 原理：当任务被拒绝，记录日志或执行替代逻辑
            System.out.println("Task rejected: " + runnable);
        };

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
            1, 2, 30, TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(1), // 小队列触发拒绝
            Executors.defaultThreadFactory(),
            customHandler // 自定义拒绝策略
        );

        // 提交4个任务，触发拒绝
        for (int i = 1; i <= 4; i++) {
            final int taskId = i;
            executor.execute(() -> {
                System.out.println("Task " + taskId + " executed by " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    /* 忽略 */
                }
            });
        }

        executor.shutdown();
    }
}