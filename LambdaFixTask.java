interface NumberChecker {
    boolean check(int number);
    // Removed void printResult() to allow lambda usage
}

public class LambdaFixTask {
    public static void main(String[] args) {
        NumberChecker isEven = number -> number % 2 == 0;
        System.out.println(isEven.check(10)); // Result: true
    }
}