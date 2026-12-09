package LAB1;

public class TaskWorker implements Runnable {
    private String workerName;
    private TaskQueue taskQueue;

    public TaskWorker(String workerName, TaskQueue taskQueue) {
        this.workerName = workerName;
        this.taskQueue = taskQueue;
    }

    @Override
    public void run() {
        String task;
        // Беремо завдання, поки черга не порожня
        while ((task = taskQueue.getTask()) != null) {
            System.out.println(workerName + " взяв у роботу: " + task);
            try {
                // Імітація часу виконання завдання (100 мс)
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(workerName + " був перерваний.");
            }
            System.out.println(workerName + " завершив: " + task);
        }
        System.out.println(workerName + " закінчив роботу (чергу вичерпано).");
    }
}