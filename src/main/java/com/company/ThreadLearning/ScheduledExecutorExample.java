package com.company.ThreadLearning;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorExample {
    public static void main(String[] args) {
        // 创建定时任务线程池（1个线程）
        // 原理：支持延迟或周期性执行任务
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        // 延迟2秒执行任务
        scheduler.schedule(() -> {
            System.out.println("Delayed task executed by " + Thread.currentThread().getName());
        }, 2, TimeUnit.SECONDS);

        // 每3秒执行一次，初始延迟1秒
        // 原理：scheduleAtFixedRate固定频率，任务时间不计入间隔
        scheduler.scheduleAtFixedRate(() -> {
            System.out.println("Periodic task executed by " + Thread.currentThread().getName());
            try {
                Thread.sleep(1000); // 模拟耗时
            } catch (InterruptedException e) {
                /* 忽略 */
            }
        }, 1, 3, TimeUnit.SECONDS);

        // 5秒后关闭
        try {
            Thread.sleep(5000);
            scheduler.shutdown();
        } catch (InterruptedException e) {
            /* 忽略 */
        }
    }
}