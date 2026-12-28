package org.example;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    static void main() throws InterruptedException {
        Instant start = Instant.now();

//        var counter = new SimpleCounter();
//        var counter = new SynchronizedCounter();
//        var counter = new LockCounter();
//        var counter = new AtomicCounter();
//        var counter = new VarHandleCounter();
        var counter = new UnsafeCounter();

        try (ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();) {
            Runnable runnable = counter::increment;

            for (int i = 0; i <= 10000000; i++) {
                executorService.submit(runnable);
            }

            executorService.shutdown();
            boolean terminatedStatus = executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
            if (terminatedStatus) {
                System.out.println("All tasks finished");
            } else {
                System.out.println("Timed out");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println(counter.get());
            System.out.println("It took " + Duration.between(start, Instant.now()).toMillis() + " ms");
        }
    }
}
