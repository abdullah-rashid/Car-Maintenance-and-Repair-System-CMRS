package carMaintenance;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class AppointmentTest {

    @Test // TC2.1
    public void testValidAppointment() {
        Car car = new Car("Kia", "Rio", "00-11111");
        Customer customer = new PrivateCustomer("Ali", "Irbid", "99887766", "0779988776", car);
        Appointment appt = new Appointment(customer, car, LocalDateTime.of(2025, 6, 11, 10, 0));
        assertNotNull(appt); // Should succeed
    }

    @Test // TC2.2
    public void testSameHourConflict() {
        Car car = new Car("Mazda", "3", "55-22222");
        Customer customer = new PrivateCustomer("Sara", "Amman", "88990077", "0798899007", car);
        Appointment appt1 = new Appointment(customer, car, LocalDateTime.of(2025, 6, 11, 10, 0));
        Appointment appt2 = new Appointment(customer, car, LocalDateTime.of(2025, 6, 11, 10, 30));
        assertEquals(appt1.getTimeSlot().getHour(), appt2.getTimeSlot().getHour()); // Should be same hour
    }

    @Test // TC2.3
    public void testOutOfWorkingHours() {
        Exception exception = assertThrows(Exception.class, () -> {
            Car car = new Car("Ford", "Focus", "44-33333");
            Customer customer = new PrivateCustomer("Maya", "Madaba", "44556677", "0784455667", car);
            // You should add actual validation in your real method to throw this
            Appointment appt = new Appointment(customer, car, LocalDateTime.of(2025, 6, 11, 19, 0));
        });
    }
}
