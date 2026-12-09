package lab01;

public class RunnableExample2 {
    public static void main(String[] args) {
        MyRunnable runnable1 = new MyRunnable("Runnable-1");
        Thread thread1 = new Thread(runnable1);
        MyRunnable runnable2 = new MyRunnable("Runnable-2");
        Thread thread2 = new Thread(runnable2);
        thread1.start();
        thread2.start();
    }
}
