package LAB1;

import java.util.LinkedList;
import java.util.Queue;

public class TaskQueue {
    private Queue<String> tasks = new LinkedList<>();

    // Додавання завдання в чергу
    public synchronized void addTask(String task) {
        tasks.add(task);
    }

    // Безпечне отримання наступного завдання з черги
    public synchronized String getTask() {
        return tasks.poll(); // Повертає завдання і видаляє його з черги (або null, якщо черга порожня)
    }
}