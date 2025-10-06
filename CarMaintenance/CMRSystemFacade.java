package carMaintenance;

import java.util.List;

public class CMRSystemFacade {

    private final FrontDeskStaff frontDesk;
    private final Mechanic mechanic;
    private final Technician technician;

    public CMRSystemFacade(FrontDeskStaff frontDesk, Mechanic mechanic, Technician technician) {
        this.frontDesk = frontDesk;
        this.mechanic = mechanic;
        this.technician = technician;
    }

    // === FrontDesk Operations ===
    public void registerCustomer(List<Customer> customers) {
        frontDesk.registerCustomer(customers);
    }

    public void scheduleAppointment(List<Appointment> appointments, List<Customer> customers) {
        frontDesk.scheduleAppointment(appointments, customers);
    }

    public void printBillByNationalId(List<Appointment> appointments) {
        frontDesk.printBillByNationalId(appointments);
    }

    public void printDailyAppointments(List<Appointment> appointments) {
        frontDesk.printDailyAppointments(appointments);
    }

    // === Mechanic Operations ===
    public void viewAppointments(List<Appointment> appointments) {
        mechanic.viewAppointments(appointments);
    }

    public void addServiceReport(List<Appointment> appointments) {
        mechanic.addServiceReport(appointments);
    }

    // === Technician Operations ===
    public void addDiagnostic(List<Appointment> appointments) {
        technician.addDiagnostic(appointments);
    }

    public void generateDailyReport(List<Appointment> appointments) {
        technician.generateDailyReport(appointments);
    }
}
