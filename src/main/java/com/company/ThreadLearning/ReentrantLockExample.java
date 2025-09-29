package com.company.ThreadLearning;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {
    private static int counter = 0;
    // 创建ReentrantLock，默认非公平锁
    // 原理：非公平锁性能更高，线程竞争时不保证先来先得
    private static final ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> incrementCounter());
        Thread t2 = new Thread(() -> incrementCounter());

        t1.start();
        t2.start();

        try {
            t1.join(); // 原理：等待t1完成，确保counter最终值正确
            t2.join();
        } catch (InterruptedException e) {
            /* 忽略 */
        }

        System.out.println("Final counter: " + counter);
    }

    private static void incrementCounter() {
        for (int i = 0; i < 1000; i++) {
            // 原理：lock()获取锁，若锁被占用，线程进入BLOCKED状态
            lock.lock();
            try {
                counter++; //  critical section，锁保护共享资源
            } finally {
                // 原理：unlock()释放锁，必须在finally中确保释放
                lock.unlock();
            }
        }
    }
}