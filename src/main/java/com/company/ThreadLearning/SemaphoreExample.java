package com.company.ThreadLearning;

import java.util.concurrent.Semaphore;

public class SemaphoreExample {
    // 创建Semaphore，允许2个线程同时访问
    // 原理：Semaphore维护许可计数，acquire获取许可，release释放许可
    private static final Semaphore semaphore = new Semaphore(2);

    public static void main(String[] args) {
        // 创建5个线程，模拟访问资源
        for (int i = 1; i <= 5; i++) {
            final int id = i;
            new Thread(() -> accessResource(id)).start();
        }
    }

    private static void accessResource(int id) {
        try {
            // 原理：acquire阻塞直到获取许可，计数减1
            System.out.println("Thread " + id + " waiting for permit");
            semaphore.acquire();
            System.out.println("Thread " + id + " acquired permit, accessing resource");
            Thread.sleep(1000); // 模拟资源访问
        } catch (InterruptedException e) {
            /* 忽略 */
        } finally {
            // 原理：release释放许可，计数加1，通知等待线程
            System.out.println("Thread " + id + " releasing permit");
            semaphore.release();
        }
    }
}