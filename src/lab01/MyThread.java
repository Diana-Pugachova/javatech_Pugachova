package lab01;

public class MyThread extends Thread {
    private String threadName;
    public MyThread(String name) {
        threadName = name;
        System.out.println("Creating " + threadName );
    }
    @Override
    public void run() {
        System.out.println("Running " + threadName );
        try {
            for(int i = 4; i > 0; i--) {
                System.out.println("Thread: " + threadName + ", Count: " + i);
                Thread.sleep(50); // Затримка на 50 мілісекунд
            }
        } catch (InterruptedException e) {
            System.out.println("Thread " + threadName + " interrupted.");
        }
        System.out.println("Thread " + threadName + " exiting.");
    }
}
