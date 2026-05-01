@FunctionalInterface
interface DiscountCalculator {
    // TODO 1: Method named calculate
    double calculate(double price);
}

public class DiscountDemo {
    public static void main(String[] args) {
        // TODO 2: 10% discount lambda
        DiscountCalculator tenPercent = price -> price * 0.90;

        // TODO 3: 25% discount lambda
        DiscountCalculator twentyFivePercent = price -> price * 0.75;

        double price = 100;

        // TODO 4 & 5: Print final prices
        System.out.println("Price after 10% discount: " + tenPercent.calculate(price));
        System.out.println("Price after 25% discount: " + twentyFivePercent.calculate(price));
    }
}