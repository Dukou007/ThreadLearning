package com.company.ThreadLearning;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ConditionTest {
    private static final ReentrantLock lock = new ReentrantLock();
    private static final Condition condition = lock.newCondition();

    public static void main(String[] args) {
        Thread producer = new Thread(() -> {
            lock.lock();
        System.out.println("Producer start");
            try {
                Thread.sleep(3000);
            condition.signal();
                System.out.println("Producer sleep done");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }finally {
                    lock.unlock();
            }
            System.out.println("Producer end");
        });
        Thread consumer = new Thread(() -> {
            lock.lock();
            System.out.println("Consumer start");
            try {
                System.out.println("consumere waiting");
                Thread.sleep(3000);
                condition.await();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }finally {
                System.out.println("Consumer end");
                lock.unlock();
            }
        });

        consumer.start();
        producer.start();
    }
}
