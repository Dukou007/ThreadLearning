package com.company.ThreadLearning;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.TimeUnit;

public class FairLockExample {
    // 公平锁：线程按请求顺序获取锁
    // 原理：公平性降低吞吐量，但避免线程饥饿
    private static final ReentrantLock lock = new ReentrantLock(true);

    public static void main(String[] args) {
        Runnable task = () -> {
            String threadName = Thread.currentThread().getName();
            // 原理：tryLock(1s)尝试获取锁，超时返回false，避免无限等待
            try {
                if (lock.tryLock(1, TimeUnit.SECONDS)) {
                    try {
                        System.out.println(threadName + ": Acquired lock");
                        Thread.sleep(500); // 模拟工作
                    } finally {
                        lock.unlock();
                        System.out.println(threadName + ": Released lock");
                    }
                } else {
                    System.out.println(threadName + ": Failed to acquire lock");
                }
            } catch (InterruptedException e) {
                /* 忽略 */
            }
        };

        // 创建多个线程竞争锁
        Thread t1 = new Thread(task, "T1");
        Thread t2 = new Thread(task, "T2");
        t1.start();
        t2.start();
    }
}