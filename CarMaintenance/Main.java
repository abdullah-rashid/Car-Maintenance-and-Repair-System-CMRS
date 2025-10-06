package carMaintenance;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static List<Customer> customerList = new ArrayList<>();
    static List<Appointment> appointmentList = new ArrayList<>();

    public static void main(String[] args) {
        FrontDeskStaff frontDesk = new FrontDeskStaff("Salma", "Amman", "111", "0791111111", "FD001");
        Mechanic mechanic = new Mechanic("Fadi", "Zarqa", "222", "0782222222", "ME001");
        Technician technician = new Technician("Nour", "Irbid", "333", "0773333333", "TE001");

        CMRSystemFacade facade = new CMRSystemFacade(frontDesk, mechanic, technician);

        while (true) {
            System.out.println("\n=== Car Maintenance System ===");
            System.out.println("Select your role:");
            System.out.println("1. Front Desk");
            System.out.println("2. Mechanic");
            System.out.println("3. Technician");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> frontDeskMenu(facade);
                case 2 -> mechanicMenu(facade);
                case 3 -> technicianMenu(facade);
                case 4 -> {
                    System.out.println("Exiting system...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void frontDeskMenu(CMRSystemFacade facade) {
        while (true) {
            System.out.println("\n[FrontDesk Menu]");
            System.out.println("1. Register Customer");
            System.out.println("2. Schedule Appointment");
            System.out.println("3. Print Bill by National ID");
            System.out.println("4. Print Daily Appointments");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> facade.registerCustomer(customerList);
                case 2 -> facade.scheduleAppointment(appointmentList, customerList);
                case 3 -> facade.printBillByNationalId(appointmentList);
                case 4 -> facade.printDailyAppointments(appointmentList);
                case 5 -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void mechanicMenu(CMRSystemFacade facade) {
        while (true) {
            System.out.println("\n[Mechanic Menu]");
            System.out.println("1. View Appointments");
            System.out.println("2. Add Service Report");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> facade.viewAppointments(appointmentList);
                case 2 -> facade.addServiceReport(appointmentList);
                case 3 -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void technicianMenu(CMRSystemFacade facade) {
        while (true) {
            System.out.println("\n[Technician Menu]");
            System.out.println("1. Add Diagnostic");
            System.out.println("2. Generate Daily Report");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> facade.addDiagnostic(appointmentList);
                case 2 -> facade.generateDailyReport(appointmentList);
                case 3 -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
