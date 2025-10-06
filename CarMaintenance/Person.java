package carMaintenance;

public abstract class Person {
    protected String name;
    protected String address;
    protected String nationalId;
    protected String contactNumber;

    public Person(String name, String address, String nationalId, String contactNumber) {
        this.name = name;
        this.address = address;
        this.nationalId = nationalId;
        this.contactNumber = contactNumber;
    }

    public String getName() {
    	
        return name;
    }

    public String getNationalId() {
        return nationalId;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getAddress() {
        return address;
    }
}
