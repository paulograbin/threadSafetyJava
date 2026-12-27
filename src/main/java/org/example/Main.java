package org.example;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {

    public static void main(String[] args) {
        Instant start = Instant.now();

        var counter = new SimpleCounter();
//        var counter = new SynchronizedCounter();
//        var counter = new LockCounter();
//        var counter = new AtomicCounter();

        try (ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();) {
            Runnable runnable = counter::increment;

        for (int i = 0; i <= 10000000; i++) {
            executorService.submit(runnable);
        }

        executorService.shutdown();
        executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);

        System.out.println(counter.get());
        System.out.println("It took " + Duration.between(start, Instant.now()).toMillis() + " ms");
    }
}