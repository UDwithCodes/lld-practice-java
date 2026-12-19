public class DiscountService {
    private DiscountStrategy discountStrategy;

    public DiscountService(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateFinalPrice(double price){
        double discount = discountStrategy.calculateDiscount(price);
        return price - discount;
    }
}
