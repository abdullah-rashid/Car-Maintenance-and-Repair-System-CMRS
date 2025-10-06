package carMaintenance;

public class PrivateCustomer extends Customer {
    public PrivateCustomer(String name, String address, String nationalId, String contactNumber, Car car) {
        super(name, address, nationalId, contactNumber, car);
        setDiscountStrategy(new NoDiscount());
    }
}
