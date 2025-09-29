package com.company.ThreadLearning;

public class SynchronizedExample {
    // 共享资源：计数器
    private static int counter = 0;

    public static void main(String[] args) {
        // 创建两个线程，共享counter
        Thread t1 = new Thread(() -> incrementCounter());
        Thread t2 = new Thread(() -> incrementCounter());

        t1.start();
        t2.start();

        // 等待线程结束
        try {
            t1.join(); // 原理：main线程等待t1完成，确保最终结果正确
            t2.join();
        } catch (InterruptedException e) {
            /* 忽略 */
        }

        System.out.println("Final counter: " + counter);
    }

    // synchronized方法：同一时刻只有一个线程可执行
    // 原理：JVM为对象分配一个锁，线程获取锁后执行，释放锁后其他线程可竞争
    private static synchronized void incrementCounter() {
        for (int i = 0; i < 1000; i++) {
            // 原理：counter++不是原子操作，可能导致数据竞争
            // synchronized确保原子性，线程安全
            counter++;
        }
    }
}