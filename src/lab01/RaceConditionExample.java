package lab01;

public class RaceConditionExample {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Thread thread1 = new Thread(new Incrementer(counter));
        Thread thread2 = new Thread(new Incrementer(counter));
        thread1.start();
        thread2.start();
        thread1.join(); // Очікування завершення потоку thread1
        thread2.join(); // Очікування завершення потоку thread2
        System.out.println("Final count: " + counter.getCount());
    }
}
