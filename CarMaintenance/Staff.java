package carMaintenance;

public abstract class Staff extends Person {
    protected String staffId;

    public Staff(String name, String address, String nationalId, String contactNumber, String staffId) {
        super(name, address, nationalId, contactNumber);
        this.staffId = staffId;
    }
}
