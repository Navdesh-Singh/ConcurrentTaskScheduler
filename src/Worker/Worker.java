package worker;

import java.util.concurrent.BlockingQueue;

import scheduler.Task;

public class Worker extends Thread {

    private final BlockingQueue<Task> readyQueue;

    public Worker(String name, BlockingQueue<Task> readyQueue) {
        super(name);
        this.readyQueue = readyQueue;
    }

    @Override
    public void run() {

        while (true) {

            try {

                Task task = readyQueue.take();

                System.out.println(getName() + " executing " + task);

                task.execute();

            } catch (InterruptedException e) {

                System.out.println(getName() + " shutting down.");

                interrupt();

                break;

            } catch (Exception e) {

                System.out.println("Task execution failed.");

                e.printStackTrace();

            }

        }

    }

}