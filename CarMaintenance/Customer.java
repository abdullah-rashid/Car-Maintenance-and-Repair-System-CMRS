package carMaintenance;

public abstract class Customer extends Person {
    protected Car car;
    protected DiscountStrategy discountStrategy;

    public Customer(String name, String address, String nationalId, String contactNumber, Car car) {
        super(name, address, nationalId, contactNumber);
        this.car = car;
    }

    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.discountStrategy = strategy;
    }

    public double getDiscountedPrice(double basePrice) {
        return basePrice - discountStrategy.getDiscount(basePrice);
    }

    public Car getCar() {
        return car;
    }
}
