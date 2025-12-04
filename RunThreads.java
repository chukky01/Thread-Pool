import java.util.concurrent.ExecutorService;  // Import ExecutorService interface for managing thread execution
import java.util.concurrent.Executors;        // Import Executors factory class to create thread pools
import java.util.concurrent.Executor;         // Import base Executor interface (not used directly in this code)


public class RunThreads {  // Define main class to demonstrate thread pool usage
    
    public static void main(String[] args) {  // Main entry point for program execution
        ExecutorService threadPool = Executors.newFixedThreadPool(2);  // Create thread pool with exactly 2 threads that can be reused
        threadPool.execute(() -> runJob("Job 1"));  // Submit first task to pool - lambda creates Runnable that calls runJob("Job 1")
        threadPool.execute(() -> runJob("Job 2"));  // Submit second task to pool - lambda creates Runnable that calls runJob("Job 2")
        threadPool.shutdown();  // Initiate graceful shutdown - pool stops accepting new tasks, waits for submitted tasks to complete
    }  // End of main method

    public static void runJob(String jobName){  // Define static method that will be executed by pool threads
        for(int i = 0; i<25; i++){  // Loop 25 times to print repeated messages from each job
            String threadName = Thread.currentThread().getName();  // Get name of thread currently executing this code (e.g., "pool-1-thread-1")
            System.out.println(jobName + " is running on " + threadName);  // Print which job is running on which thread to show concurrent execution
        }  // End of for loop
    }  // End of runJob method
}  // End of RunThreads class
