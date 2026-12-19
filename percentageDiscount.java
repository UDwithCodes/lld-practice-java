public class percentageDiscount implements DiscountStrategy{
    public double calculateDiscount(double price){
        return price * 0.2;
    }
}
