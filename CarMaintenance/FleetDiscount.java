package carMaintenance;

public class FleetDiscount implements DiscountStrategy {
    @Override
    public double getDiscount(double basePrice) {
        return basePrice * 0.30;
    }
}
