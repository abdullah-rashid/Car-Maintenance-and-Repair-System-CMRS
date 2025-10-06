package carMaintenance;

public class StaffDiscount implements DiscountStrategy {
    @Override
    public double getDiscount(double basePrice) {
        return basePrice * 0.50;
    }
}
