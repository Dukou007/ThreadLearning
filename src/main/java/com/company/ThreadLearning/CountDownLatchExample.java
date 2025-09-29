package com.company.ThreadLearning;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchExample {
    // 创建CountDownLatch，计数3
    // 原理：主线程等待计数归零，子线程完成任务后减计数
    private static final CountDownLatch latch = new CountDownLatch(3);

    public static void main(String[] args) {
        // 创建3个工作线程
        for (int i = 1; i <= 3; i++) {
            System.out.println("contiune..............");
            final int id = i;
            new Thread(() -> workerTask(id)).start();
        }

        try {
            // 原理：await阻塞主线程，直到latch计数归零
            System.out.println("Main thread waiting...");
            latch.await();
            System.out.println("All tasks completed, main thread proceeding");
        } catch (InterruptedException e) {
            /* 忽略 */
        }
    }

    private static void workerTask(int id) {
        System.out.println("Worker " + id + " starting");
        try {
            Thread.sleep(1000 * id); // 模拟不同耗时
        } catch (InterruptedException e) {
            /* 忽略 */
        }
        // 原理：countDown减计数，计数为0时唤醒await线程
        System.out.println("Worker " + id + " completed");
        latch.countDown();
    }
}