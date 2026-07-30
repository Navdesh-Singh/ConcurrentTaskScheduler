import scheduler.TaskScheduler;

import java.util.concurrent.TimeUnit;

public class ApplicationRunner {

    public static void main(String[] args) {

        TaskScheduler scheduler =
                new TaskScheduler(3);

        scheduler.schedule(() -> {

            System.out.println("Task 1");

        },5, TimeUnit.SECONDS);

        scheduler.schedule(() -> {

            int sum = 0;

            for(int i=1;i<=100;i++)
                sum += i;

            System.out.println(sum);

        },5, TimeUnit.SECONDS);

        scheduler.schedule(() -> {

            System.out.println("Task 3");

        },10, TimeUnit.SECONDS);

        try {

            scheduler.executeTasks();

        } catch (InterruptedException e) {

            e.printStackTrace();

        }

    }

}