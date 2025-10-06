package carMaintenance;

import java.util.List;
import java.util.Scanner;

public class Technician extends Staff {
    private static Scanner scanner = new Scanner(System.in);

    public Technician(String name, String address, String nationalId, String contactNumber, String staffId) {
        super(name, address, nationalId, contactNumber, staffId);
    }

    public void addDiagnostic(List<Appointment> appointments) {
        System.out.print("Enter customer National ID: ");
        String nationalId = scanner.nextLine();

        for (Appointment a : appointments) {
            if (a.getCustomer().getNationalId().equals(nationalId)) {
                System.out.print("Issues found: ");
                String issues = scanner.nextLine();
                System.out.print("Recommended actions: ");
                String actions = scanner.nextLine();
                Diagnostic diagnostic = new Diagnostic(issues, actions);
                a.getService().setDiagnostic(diagnostic);
                System.out.println("Diagnostic report added.");
                return;
            }
        }
        System.out.println("No appointment found for that national ID.");
    }

    public void generateDailyReport(List<Appointment> appointments) {
        System.out.println("\n[Technician] Daily Service Report:");
        for (Appointment a : appointments) {
            System.out.println("National ID: " + a.getCustomer().getNationalId());
            System.out.println("Car Plate: " + a.getCar().getPlateNumber());
            System.out.println("Time: " + a.getTimeSlot());
            if (a.getService().getServiceReport() != null) {
                System.out.println("Repairs: " + a.getService().getServiceReport().getReportDetails());
            } else {
                System.out.println("Repairs: [Not provided]");
            }

            if (a.getService().getDiagnostic() != null) {
                System.out.println("Diagnostics: " + a.getService().getDiagnostic().getDiagnosticDetails());
            } else {
                System.out.println("Diagnostics: [Not provided]");
            }
            System.out.println("---------------------------------------");
        }
    }
}
