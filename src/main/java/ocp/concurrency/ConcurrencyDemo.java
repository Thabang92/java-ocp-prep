package ocp.concurrency;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/** Topic: executors, CompletableFuture, synchronization, virtual threads (Java 21). */
public class ConcurrencyDemo {
    static int syncCounter = 0;
    static final Object LOCK = new Object();

    public static void main(String[] args) throws Exception {
        // ExecutorService is AutoCloseable since Java 19: close() waits for tasks
        try (ExecutorService ex = Executors.newFixedThreadPool(4)) {
            Future<Integer> f = ex.submit(() -> 6 * 7);
            System.out.println(f.get());                              // 42

            AtomicInteger atomic = new AtomicInteger();
            List<Callable<Void>> tasks = new ArrayList<>();
            for (int i = 0; i < 1000; i++) {
                tasks.add(() -> {
                    atomic.incrementAndGet();                         // thread-safe
                    synchronized (LOCK) { syncCounter++; }            // thread-safe
                    return null;
                });
            }
            ex.invokeAll(tasks);                                      // blocks until all finish
            System.out.println(atomic.get() + " " + syncCounter);     // 1000 1000
        }

        // CompletableFuture composition
        String r = CompletableFuture.supplyAsync(() -> "a")
                .thenApply(String::toUpperCase)
                .thenCombine(CompletableFuture.supplyAsync(() -> "b"), (x, y) -> x + y)
                .join();
        System.out.println(r);                                        // Ab

        CompletableFuture<Integer> boom = CompletableFuture.supplyAsync(() -> 1 / 0);
        System.out.println(boom.exceptionally(t -> -1).join());       // -1

        // Virtual threads
        Thread vt = Thread.ofVirtual().start(() -> System.out.println("virtual? " + Thread.currentThread().isVirtual()));
        vt.join();
        try (var vex = Executors.newVirtualThreadPerTaskExecutor()) {
            System.out.println(vex.submit(() -> "from virtual thread").get());
        }

        // Concurrent collections
        ConcurrentHashMap<String, Integer> chm = new ConcurrentHashMap<>();
        chm.merge("k", 1, Integer::sum);
        chm.merge("k", 1, Integer::sum);
        System.out.println(chm);                                      // {k=2}

        // Thread basics: start() runs a NEW thread, run() just calls the method on the caller's thread
        Thread t = new Thread(() -> System.out.println("running on: " + Thread.currentThread().getName()));
        t.setName("worker-1");
        t.run();      // prints "running on: main"
        t.start();    // prints "running on: worker-1"
        t.join();
    }
}
