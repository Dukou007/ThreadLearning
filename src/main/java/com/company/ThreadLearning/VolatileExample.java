package com.company.ThreadLearning;

public class VolatileExample {
    // volatile确保变量修改立即可见
    private static volatile boolean running = true;

    public static void main(String[] args) {
        // 工作线程
        Thread worker = new Thread(() -> {
            // 原理：volatile保证running的最新值被读取
            while (running) {
                System.out.println("Worker running...");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    /* 忽略 */
                }
            }
            System.out.println("Worker stopped.");
        });

        // 控制线程
        Thread controller = new Thread(() -> {
            try {
                Thread.sleep(3000); // 模拟等待
                // 原理：volatile确保running修改立即写入主内存
                running = false;
                System.out.println("Controller: Stop signal sent.");
            } catch (InterruptedException e) {
                /* 忽略 */
            }
        });

        worker.start();
        controller.start();
    }
}