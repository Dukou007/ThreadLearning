package com.company.ThreadLearning;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolExample {
    public static void main(String[] args) {
        // 创建固定大小线程池（2个线程）
        // 原理：线程池维护固定数量线程，任务排队执行，复用线程
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // 提交5个任务
        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            // 原理：submit将任务交给线程池，线程空闲时执行
            executor.submit(() -> {
                System.out.println("Task " + taskId + " executed by " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000); // 模拟任务耗时
                } catch (InterruptedException e) {
                    /* 忽略 */
                }
            });
        }

        // 原理：shutdown允许已提交任务执行完，不接受新任务
        executor.shutdown();
    }
}