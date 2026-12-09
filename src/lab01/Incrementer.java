package lab01;

public class Incrementer implements Runnable {
    private Counter counter;
    public Incrementer(Counter counter) {
        this.counter = counter;
    }
    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter.increment();
        }
    }
}
