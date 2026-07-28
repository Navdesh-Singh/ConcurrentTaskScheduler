import java.util.concurrent.TimeUnit;

import scheduler.*;

class ApplicationRunner {
    public static void main(String[] arg) {
        System.out.println("Hello World");

        TaskScheduler scheduler = new TaskScheduler();
        scheduler.schedule(() -> {
            System.out.println("Task 1 is running");
        }, 15, TimeUnit.SECONDS);

        scheduler.schedule(() -> {
           int result = 0;
           for (int i = 1; i <= 5; i++) {
                result += i;
            }
            System.out.println("Task 2 result: " + result);
        },10, TimeUnit.SECONDS);

        scheduler.schedule(() -> {
            System.out.println("Task 3 is running");
            for(int i = 1; i <= 3; i++) {
                System.out.println("Task 3 - iteration " + i);
            }
        }, 5, TimeUnit.SECONDS);
        try {
            scheduler.executeTasks();
        } catch (InterruptedException e) {
            System.out.println("Task execution interrupted");
            e.printStackTrace();
        }
    }


}
