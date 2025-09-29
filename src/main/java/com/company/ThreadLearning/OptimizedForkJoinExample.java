package com.company.ThreadLearning;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

class FibonacciTask extends RecursiveTask<Long> {
    private final int n;
    private static final int THRESHOLD = 10; // 优化：阈值控制任务粒度

    FibonacciTask(int n) {
        this.n = n;
    }

    @Override
    protected Long compute() {
        // 原理：小任务直接计算，减少fork/join开销
        if (n <= THRESHOLD) {
            return computeFibonacci(n);
        } else {
            // 分割任务：计算fib(n-1)和fib(n-2)
            // 原理：fork异步执行子任务，join等待结果合并
            FibonacciTask left = new FibonacciTask(n - 1);
            FibonacciTask right = new FibonacciTask(n - 2);
            left.fork(); // 异步提交左任务到线程池
            Long rightResult = right.compute(); // 右任务直接计算（优化：减少fork）
            Long leftResult = left.join(); // 等待左任务结果
            return leftResult + rightResult;
        }
    }

    // 直接计算斐波那契（递归）
    private long computeFibonacci(int n) {
        if (n <= 1) return n;
        return computeFibonacci(n - 1) + computeFibonacci(n - 2);
    }
}

public class OptimizedForkJoinExample {
    public static void main(String[] args) {
        // 创建ForkJoinPool，指定并行度
        // 原理：并行度控制线程数，匹配CPU核心提高效率
        ForkJoinPool pool = new ForkJoinPool(Runtime.getRuntime().availableProcessors());
        FibonacciTask task = new FibonacciTask(40);
        long start = System.currentTimeMillis();
        // 提交任务，阻塞直到结果返回
        // 原理：invoke启动任务，内部工作窃取优化线程利用率
        long result = pool.invoke(task);
        System.out.println("Fibonacci(40): " + result + ", Time: " + (System.currentTimeMillis() - start) + "ms");
        pool.shutdown();
    }
}