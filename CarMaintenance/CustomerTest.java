package carMaintenance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test // TC1.1
    public void testStaffDiscount() {
        Car car = new Car("BMW", "X5", "33-11223");
        Customer staff = new StaffCustomer("Reem", "Irbid", "123456789", "0771234567", car);
        assertEquals(25.0, staff.getDiscountedPrice(50.0), 0.01); // 50% discount
    }

    @Test // TC1.2
    public void testFleetDiscount() {
        Car car = new Car("Toyota", "Corolla", "11-99999");
        Customer fleet = new FleetCustomer("Zain", "Amman", "9988776655", "0792222333", car);
        assertEquals(35.0, fleet.getDiscountedPrice(50.0), 0.01); // 30% discount
    }

    @Test // TC1.3
    public void testPrivateDiscount() {
        Car car = new Car("Hyundai", "Elantra", "88-77665");
        Customer privateC = new PrivateCustomer("Ahmad", "Zarqa", "11223344", "0789001122", car);
        assertEquals(50.0, privateC.getDiscountedPrice(50.0), 0.01); // No discount
    }
}


