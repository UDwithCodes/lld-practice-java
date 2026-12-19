public class Main {
    public static void main(String[] args){
        DiscountStrategy  percentageStrategy = new percentageDiscount();
        double price = 1000.0;
        DiscountService discountService = new DiscountService(percentageStrategy);
        double finalPrice = discountService.calculateFinalPrice(price);
        System.out.println("Final Price after discount: " + finalPrice);
    }
}
