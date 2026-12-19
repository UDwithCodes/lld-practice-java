public class NoDiscount implements DiscountStrategy {
    public double calculateDiscount(double price) {
        return 0.0;
    }
}
