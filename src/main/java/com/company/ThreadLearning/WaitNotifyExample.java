package com.company.ThreadLearning;

public class WaitNotifyExample {
    public static void main(String[] args) {
        // 共享对象，用于线程通信
        Object lock = new Object();

        // 生产者线程
        Thread producer = new Thread(() -> {
            synchronized (lock) {
                System.out.println("Producer: Producing...");
                try {
                    Thread.sleep(1000); // 模拟生产
                    // 原理：notify唤醒一个等待lock的线程
                    lock.notify();
                    System.out.println("Producer: Notified consumer.");
                } catch (InterruptedException e) {
                    /* 忽略 */
                }
            }
        });

        // 消费者线程
        Thread consumer = new Thread(() -> {
            synchronized (lock) {
                System.out.println("Consumer: Waiting...");
                try {
                    // 原理：wait释放锁，线程进入WAITING状态，直到被notify唤醒
                    lock.wait();
                    System.out.println("Consumer: Consumed.");
                } catch (InterruptedException e) {
                    /* 忽略 */
                }
            }
        });

        consumer.start();
        producer.start();
    }
}