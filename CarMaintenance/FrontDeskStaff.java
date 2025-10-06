package carMaintenance;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class FrontDeskStaff extends Staff {
    private static Scanner scanner = new Scanner(System.in);

    public FrontDeskStaff(String name, String address, String nationalId, String contactNumber, String staffId) {
        super(name, address, nationalId, contactNumber, staffId);
    }

    public void registerCustomer(List<Customer> customerList) {
    
        System.out.print("Enter customer type (private/fleet/staff): ");
        String type = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        System.out.print("National ID: ");
        String nationalId = scanner.nextLine();
        for (Customer existing : customerList) {
    	    if (existing.getNationalId().equals(nationalId)) {
    	        System.out.println("A customer with this National ID already exists.");
    	        return;
    	    }
    	}

        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Car Make: ");
        String make = scanner.nextLine();
        System.out.print("Car Model: ");
        String model = scanner.nextLine();
        System.out.print("Plate Number: ");
        String plate = scanner.nextLine();
        
        for (Customer existing : customerList) {
            if (existing.getCar().getPlateNumber().equals(plate)) {
                System.out.println("A car with this plate number already exists.");
                return;
            }
        }


        Car car = new Car(make, model, plate);
        Customer customer = CustomerFactory.createCustomer(type, name, address, nationalId, phone, car);
        customerList.add(customer);
        System.out.println("Customer registered successfully.");
    }

    public void scheduleAppointment(List<Appointment> appointmentList, List<Customer> customerList) {
        System.out.print("Enter National ID of customer: ");
        String nationalId = scanner.nextLine();
        Customer foundCustomer = null;

        for (Customer c : customerList) {
            if (c.getNationalId().equals(nationalId)) {
                foundCustomer = c;
                break;
            }
        }

        if (foundCustomer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.print("Enter appointment time (YYYY-MM-DDTHH:MM): ");
        String timeInput = scanner.nextLine();
        LocalDateTime timeSlot = LocalDateTime.parse(timeInput);
        int hour = timeSlot.getHour();
        if (hour < 8 || hour > 17) {
            System.out.println("Invalid time: Appointments must be scheduled between 08:00 and 17:00.");
            return;
        }

        for (Appointment appt : appointmentList) {
            int scheduledHour = appt.getTimeSlot().getHour();
            if (appt.getTimeSlot().toLocalDate().equals(timeSlot.toLocalDate()) &&
                scheduledHour == hour) {
                System.out.println("That hour is already booked. Only one car per hour is allowed.");
                return;
            }
        }

        Appointment newAppointment = new Appointment(foundCustomer, foundCustomer.getCar(), timeSlot);
        appointmentList.add(newAppointment);
        System.out.println("Appointment scheduled successfully.");
    }

    public void printBillByNationalId(List<Appointment> appointmentList) {
        System.out.print("Enter National ID: ");
        String nationalId = scanner.nextLine();
        for (Appointment appt : appointmentList) {
            if (appt.getCustomer().getNationalId().equals(nationalId)) {
                double price = appt.getService().calculateFinalPrice(appt.getCustomer());
                System.out.println("Customer: " + appt.getCustomer().getName());
                System.out.println("Car Plate: " + appt.getCar().getPlateNumber());
                System.out.println("Final Bill: " + price + " JD");
                return;
            }
        }
        System.out.println("No appointment found for that national ID.");
    }

    public void printDailyAppointments(List<Appointment> appointments) {
        System.out.println("Today's Appointments:");
        for (Appointment appt : appointments) {
            System.out.println("Time: " + appt.getTimeSlot());
            System.out.println("Customer: " + appt.getCustomer().getName());
            System.out.println("Car Plate: " + appt.getCar().getPlateNumber());
            System.out.println("-------------------------------");
        }
    }
}