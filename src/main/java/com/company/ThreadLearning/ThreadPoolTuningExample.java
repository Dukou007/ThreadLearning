package com.company.ThreadLearning;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class ThreadPoolTuningExample {
    public static void main(String[] args) {
        // 核心2线程，最大4线程，队列容量3，空闲线程存活30秒
        // 原理：核心线程优先执行，队列满后创建非核心线程，空闲超时回收
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
            2, // corePoolSize：适合CPU密集任务，设为CPU核心数
            4, // maximumPoolSize：IO密集任务可适当增加
            30, TimeUnit.SECONDS, // keepAliveTime：回收空闲线程，节省资源
            new LinkedBlockingQueue<>(3), // 队列：控制任务缓冲
            Executors.defaultThreadFactory()
        );

        // 提交10个任务，观察线程池行为
        for (int i = 1; i <= 10; i++) {
            final int taskId = i;
            executor.execute(() -> {
                System.out.println("Task " + taskId + " executed by " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000); // 模拟任务耗时
                } catch (InterruptedException e) {
                    /* 忽略 */
                }
            });
        }

        executor.shutdown();
    }
}