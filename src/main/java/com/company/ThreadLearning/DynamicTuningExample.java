package com.company.ThreadLearning;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class DynamicTuningExample {
    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
            1, 3, 30, TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(2),
            Executors.defaultThreadFactory()
        );

        // 动态调整核心线程数
        // 原理：setCorePoolSize可动态改变核心线程数，适应负载变化
        executor.setCorePoolSize(2);
        System.out.println("Core pool size set to: " + executor.getCorePoolSize());

        // 提交任务
        for (int i = 1; i <= 5; i++) {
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

        // 监控线程池状态
        System.out.println("Active threads: " + executor.getActiveCount());
        System.out.println("Queue size: " + executor.getQueue().size());

        executor.shutdown();
    }
}