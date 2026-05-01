public class CounterRaceCondition {

    static int counter = 0;

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                // Using a synchronized block to ensure thread safety
                synchronized (CounterRaceCondition.class) {
                    counter++;
                }
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                // Both threads must synchronize on the same object/class
                synchronized (CounterRaceCondition.class) {
                    counter++;
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        // With synchronization, this will now always print: Counter: 2000
        System.out.println("Counter: " + counter);
    }
}