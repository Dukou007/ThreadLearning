package com.company.ThreadLearning;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;

public class ConditionExample {
    private static final ReentrantLock lock = new ReentrantLock();
    // 创建Condition，绑定到lock
    // 原理：Condition类似Object的wait/notify，允许更细粒度的线程控制
    private static final Condition condition = lock.newCondition();

    public static void main(String[] args) {
        Thread producer = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Producer: Producing...");
                Thread.sleep(1000); // 模拟生产
                System.out.println("sleep done ");
                // 原理：signal()唤醒一个等待condition的线程
                condition.signal();
                System.out.println("Producer: Signaled consumer.");
            } catch (InterruptedException e) {
                /* 忽略 */
            } finally {
                System.out.println("yeap??????");
                lock.unlock();
            }
        });

        Thread consumer = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Consumer: Waiting...");
                // 原理：await()释放锁，线程等待，直到signal()唤醒
                condition.await();
                System.out.println("Consumer: Consumed.");
            } catch (InterruptedException e) {
                /* 忽略 */
            } finally {
                lock.unlock();
            }
        });

        consumer.start();
        producer.start();
    }
}