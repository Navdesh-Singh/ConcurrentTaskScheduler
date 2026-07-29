package scheduler;

public class Task implements Comparable<Task> {
    private final Runnable work;
    private final long executionTime;
    public Task(Runnable work, long executionTime) {
        this.work = work;
        this.executionTime = executionTime;
    }


    public void execute() {
        work.run();
    }

    @Override
    public int compareTo(Task other) {
        return Long.compare(this.executionTime, other.executionTime);
    }


    public long getExecutionTime() {
        return this.executionTime;
    }

    @Override
    public String toString() {
        return "Task{" +
                "executionTime=" + executionTime +
                '}';
    }

}
