import java.util.concurrent.*;
import java.util.*;

public class first {

    private static final ExecutorService executor =
            Executors.newFixedThreadPool(4);

    public static CompletableFuture<Integer> processTask(int n) {

        return CompletableFuture.supplyAsync(() -> {
            System.out.println(
                "Processing " + n + " | Thread: " +
                Thread.currentThread().getName()
            );

            return n * n;

        }, executor);
    }

    public static void main(String[] args) {

        try {
            List<CompletableFuture<Integer>> tasks =
                    new ArrayList<>();

            for (int i = 1; i <= 10; i++) {
                tasks.add(processTask(i));
            }

            CompletableFuture<Void> allTasks =
                    CompletableFuture.allOf(
                        tasks.toArray(new CompletableFuture[0])
                    );

            allTasks.thenRun(() -> {
                System.out.println("\nAll Tasks Completed:");

                tasks.forEach(task ->
                    System.out.println(task.join())
                );

            }).join();

        } finally {
            executor.shutdown();
        }
    }
}

