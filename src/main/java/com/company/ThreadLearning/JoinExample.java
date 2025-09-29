package com.company.ThreadLearning;

public class JoinExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("t1 running...");
                System.out.println(Thread.currentThread().getName());// 模拟工作
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                /* 忽略 */
            }
            System.out.println("t1 finished.");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("t2 running...");
                System.out.println(Thread.currentThread().getName());// 模拟工作
            try {
                Thread.sleep(1000); // 模拟工作

            } catch (InterruptedException e) {
                /* 忽略 */
            }
            System.out.println("t2 finished.");
        });

        t1.start();
        t2.start();
        try {
            t1.join(); // 主线程等待 t1 完成
            t2.join(); // 主线程等待 t2 完成
        } catch (InterruptedException e) {
            /* 忽略 */
        }
        System.out.println("Main thread finished.   "+Thread.currentThread().getName());
    }
}