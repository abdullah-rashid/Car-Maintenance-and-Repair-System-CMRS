package carMaintenance;

public class FleetCustomer extends Customer {
    public FleetCustomer(String name, String address, String nationalId, String contactNumber, Car car) {
        super(name, address, nationalId, contactNumber, car);
        setDiscountStrategy(new FleetDiscount());
    }
}
