package carMaintenance;

import java.util.List;
import java.util.Scanner;

public class Mechanic extends Staff {
    private static Scanner scanner = new Scanner(System.in);

    public Mechanic(String name, String address, String nationalId, String contactNumber, String staffId) {
        super(name, address, nationalId, contactNumber, staffId);
    }

    public void viewAppointments(List<Appointment> appointments) {
        System.out.println("\n[Mechanic] Scheduled Appointments:");
        for (Appointment a : appointments) {
            System.out.println("Time: " + a.getTimeSlot());
            System.out.println("Customer: " + a.getCustomer().getName());
            System.out.println("Car: " + a.getCar().getPlateNumber());
            System.out.println("-----------------------------");
        }
    }

    public void addServiceReport(List<Appointment> appointments) {
        System.out.print("Enter customer National ID: ");
        String nationalId = scanner.nextLine();

        for (Appointment a : appointments) {
            if (a.getCustomer().getNationalId().equals(nationalId)) {
                System.out.print("Repairs performed: ");
                String repairs = scanner.nextLine();
                System.out.print("Parts used: ");
                String parts = scanner.nextLine();
                ServiceReport report = new ServiceReport(repairs, parts);
                a.getService().setServiceReport(report);
                System.out.println("Service report added.");
                return;
            }
        }
        System.out.println("No appointment found for that national ID.");
    }
}
