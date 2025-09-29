package com.company.ThreadLearning;

import java.util.concurrent.ForkJoinPool;

public class OptimizedForkJoinTest {
    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool(Runtime.getRuntime().availableProcessors());
        System.out.println("core is  "+pool.getPoolSize()+"    "+Runtime.getRuntime().availableProcessors());
        FibonacciJob task= new FibonacciJob(40);
        long start = System.currentTimeMillis();
        long  result = pool.invoke(task);
        System.out.println("Fibonacci(40): " + result + ", Time: " + (System.currentTimeMillis() - start) + "ms");
        pool.shutdown();
    }


}
