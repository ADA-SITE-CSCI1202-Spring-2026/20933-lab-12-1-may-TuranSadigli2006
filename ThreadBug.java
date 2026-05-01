public class ThreadBug {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            System.out.println("Running in another thread");
        });

        t.start(); // Fixed: changed from t.run() to t.start()
        System.out.println("Main finished");
    }
}