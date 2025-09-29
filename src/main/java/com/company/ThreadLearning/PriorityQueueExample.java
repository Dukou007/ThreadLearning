package com.company.ThreadLearning;

import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class PriorityTask implements Runnable, Comparable<PriorityTask> {
    private final int priority; // 低值高优先级
    private final String name;

    PriorityTask(int priority, String name) {
        this.priority = priority;
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println("Executing: " + name + " (priority: " + priority + ")");
        try { Thread.sleep(1000); } catch (InterruptedException e) { /* 忽略 */ }
    }

    @Override
    public int compareTo(PriorityTask other) {
        // 原理：优先级低值先执行，队列按优先级排序
        return Integer.compare(this.priority, other.priority);
    }
}

public class PriorityQueueExample {
    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
            2, 2, 30, TimeUnit.SECONDS,
            new PriorityBlockingQueue<>(), // 优先级队列
            Executors.defaultThreadFactory()
        );

        // 提交任务：优先级1（高）、3（低）
        executor.execute(new PriorityTask(1, "High Priority Task"));
        executor.execute(new PriorityTask(3, "Low Priority Task"));
        executor.execute(new PriorityTask(2, "Medium Task"));

        executor.shutdown();
    }
}