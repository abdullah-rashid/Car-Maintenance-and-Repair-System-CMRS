package carMaintenance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

public class RoleFunctionalityTest {

    @Test // TC3.1 – Mechanic adds service report
    public void testAddServiceReport() {
        Car car = new Car("Toyota", "Yaris", "11-22121");
        Customer customer = new StaffCustomer("Yousef", "Aqaba", "444555666", "0794445556", car);
        Appointment appointment = new Appointment(customer, car, java.time.LocalDateTime.of(2025, 6, 11, 10, 0));
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(appointment);

        Mechanic mechanic = new Mechanic("Fadi", "Zarqa", "222", "0782222222", "ME001");
        mechanic.addServiceReport(appointments); // Assumes this method doesn't require Scanner in test mode
        assertNotNull(appointment.getService().getServiceReport());
    }

    @Test // TC3.2 – Technician adds diagnostic
    public void testAddDiagnostic() {
        Car car = new Car("Honda", "Civic", "77-88888");
        Customer customer = new FleetCustomer("TechFleet", "Amman", "666777888", "0776677888", car);
        Appointment appointment = new Appointment(customer, car, java.time.LocalDateTime.of(2025, 6, 11, 11, 0));
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(appointment);

        Technician tech = new Technician("Nour", "Irbid", "333", "0773333333", "TE001");
        tech.addDiagnostic(appointments); // Assumes this method is adapted for testing
        assertNotNull(appointment.getService().getDiagnostic());
    }

    @Test // TC3.3 – FrontDesk calculates correct bill
    public void testPrintBillByNationalId() {
        Car car = new Car("BMW", "X1", "55-99999");
        Customer customer = new StaffCustomer("Reem", "Irbid", "123456789", "0771234567", car);
        Appointment appointment = new Appointment(customer, car, java.time.LocalDateTime.of(2025, 6, 11, 11, 0));
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(appointment);

        FrontDeskStaff frontDesk = new FrontDeskStaff("Salma", "Amman", "111", "0791111111", "FD001");
        double price = appointment.getService().calculateFinalPrice(customer);
        assertEquals(25.0, price, 0.01);
    }
}
