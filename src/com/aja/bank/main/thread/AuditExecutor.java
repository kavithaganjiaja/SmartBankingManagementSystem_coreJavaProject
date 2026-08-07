package com.aja.bank.main.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AuditExecutor {

    private static final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private AuditExecutor() {
    }

    public static void execute(Runnable task) {
        executor.submit(task);
    }

    public static void shutdown() {
        executor.shutdown();
    }
}