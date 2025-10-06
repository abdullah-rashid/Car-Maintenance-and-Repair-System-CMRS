package carMaintenance;

public class CustomerFactory {
    public static Customer createCustomer(String type, String name, String address,
                                          String nationalId, String contactNumber, Car car) {
        switch (type.toLowerCase()) {
            case "private":
                return new PrivateCustomer(name, address, nationalId, contactNumber, car);
            case "fleet":
                return new FleetCustomer(name, address, nationalId, contactNumber, car);
            case "staff":
                return new StaffCustomer(name, address, nationalId, contactNumber, car);
            default:
                throw new IllegalArgumentException("Invalid customer type");
        }
    }
}
