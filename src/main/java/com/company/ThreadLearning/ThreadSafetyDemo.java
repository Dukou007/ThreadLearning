package com.company.ThreadLearning;

// 线程不安全示例：计数器
class Counter {
    private int count = 0;

    public void increment() {
        count++; // 非原子操作，可能导致数据不一致
    }

    public int getCount() {
        return count;
    }
}

public class ThreadSafetyDemo {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("最终计数：" + counter.getCount()); // 可能不是 2000
    }
}