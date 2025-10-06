package carMaintenance;

public class NoDiscount implements DiscountStrategy {
    @Override
    public double getDiscount(double basePrice) {
        return 0;
    }
}
