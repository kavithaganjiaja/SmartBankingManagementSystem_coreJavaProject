package com.aja.bank.main.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TransactionExecutor {

    private static final ExecutorService executor =
            Executors.newFixedThreadPool(5);

    private TransactionExecutor() {
    }

    public static void submit(Runnable task) {
        executor.submit(task);
    }

    public static void shutdown() {
    	executor.shutdown();

        try {
            if (!executor.awaitTermination(5, java.util.concurrent.TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

    }
}