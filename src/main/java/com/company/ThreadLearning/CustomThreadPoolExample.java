package com.company.ThreadLearning;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class CustomThreadPoolExample {
    public static void main(String[] args) {
        // 自定义线程池：核心2线程，最大4线程，队列容量3，空闲线程存活60秒
        // 原理：核心线程常驻，任务超核心时队列存储，队列满时创建新线程至最大
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
            2, // corePoolSize
            4, // maximumPoolSize
            60, TimeUnit.SECONDS, // keepAliveTime
            new LinkedBlockingQueue<>(3), // 任务队列
            Executors.defaultThreadFactory()
        );

        // 提交8个任务
        for (int i = 1; i <= 8; i++) {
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

        // 原理：队列满且线程达最大时，新任务抛RejectedExecutionException
        executor.shutdown();
    }
}