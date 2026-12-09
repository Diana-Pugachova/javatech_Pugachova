package LAB1;

public class TaskQueueExample {
    public static void main(String[] args) throws InterruptedException {
        TaskQueue queue = new TaskQueue();

        // Наповнюємо чергу завданнями
        for (int i = 1; i <= 8; i++) {
            queue.addTask("Завдання №" + i + " (виведення повідомлення)");
        }

        // Створюємо 3 потоки-виконавці
        Thread worker1 = new Thread(new TaskWorker("Виконавець-1", queue));
        Thread worker2 = new Thread(new TaskWorker("Виконавець-2", queue));
        Thread worker3 = new Thread(new TaskWorker("Виконавець-3", queue));

        // Запускаємо потоки
        worker1.start();
        worker2.start();
        worker3.start();

        // Очікуємо завершення всіх потоків
        worker1.join();
        worker2.join();
        worker3.join();

        System.out.println("Усі завдання з черги успішно виконані!");
    }
}