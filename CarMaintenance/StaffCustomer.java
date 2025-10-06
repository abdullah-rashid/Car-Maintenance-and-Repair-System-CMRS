package carMaintenance;

public class StaffCustomer extends Customer {
    public StaffCustomer(String name, String address, String nationalId, String contactNumber, Car car) {
        super(name, address, nationalId, contactNumber, car);
        setDiscountStrategy(new StaffDiscount());
    }
}
