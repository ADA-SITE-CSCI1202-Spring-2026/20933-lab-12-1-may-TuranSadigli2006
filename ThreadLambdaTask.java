public class ThreadLambdaTask {
    public static void main(String[] args) {
        // TODO 1: Create thread using lambda
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(i);
            }
        });

        // TODO 2: Start thread
        t1.start();

        System.out.println("Main method finished.");
    }
}