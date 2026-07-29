package scheduler;

import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

public class TaskScheduler {
    private PriorityQueue<Task> taskQueue;

    public TaskScheduler() {
        taskQueue = new PriorityQueue<>();
    }

    public void schedule(Runnable task, long delay, TimeUnit unit) {
        long executionTime = System.currentTimeMillis() + unit.toMillis(delay);
        taskQueue.add(new Task(task, executionTime));
    }

    // public void addTask(Task task) {
    // taskQueue.add(task);
    // }

    public void executeTasks() throws InterruptedException {

        while (!taskQueue.isEmpty()) {

            Task task = taskQueue.peek();

            long currentTime = System.currentTimeMillis();

            if (currentTime >= task.getExecutionTime()) {

                taskQueue.poll();

                try {
                    task.execute();
                } catch (Exception e) {
                    // e.printStackTrace();
                    System.out.println(
                            "Exception during task execution during " + task.toString() + ": " + e.getMessage());
                }
                // task.execute();

            } else {

                long waitTime = task.getExecutionTime() - currentTime;

                Thread.sleep(waitTime);
            }
        }

    }

}
