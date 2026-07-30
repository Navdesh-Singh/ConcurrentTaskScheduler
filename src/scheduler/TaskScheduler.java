package scheduler;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import worker.Worker;

public class TaskScheduler {

    private final PriorityQueue<Task> taskQueue;

    private final BlockingQueue<Task> readyQueue;

    private final List<Worker> workers;

    public TaskScheduler(int numberOfWorkers) {

        taskQueue = new PriorityQueue<>();

        readyQueue = new LinkedBlockingQueue<>();

        workers = new ArrayList<>();

        for (int i = 1; i <= numberOfWorkers; i++) {

            Worker worker =
                    new Worker("Worker-" + i, readyQueue);

            workers.add(worker);

            worker.start();

        }

    }

    public void schedule(Runnable task,
                         long delay,
                         TimeUnit unit) {

        long executionTime =
                System.currentTimeMillis() +
                unit.toMillis(delay);

        taskQueue.add(new Task(task, executionTime));

    }

    public void executeTasks() throws InterruptedException {

        while (!taskQueue.isEmpty()) {

            Task task = taskQueue.peek();

            long currentTime =
                    System.currentTimeMillis();

            if (currentTime >= task.getExecutionTime()) {

                readyQueue.put(taskQueue.poll());

            } else {

                long waitTime =
                        task.getExecutionTime()
                                - currentTime;

                Thread.sleep(waitTime);

            }

        }

    }

}