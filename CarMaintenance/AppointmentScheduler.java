package carMaintenance;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AppointmentScheduler {
    private List<Appointment> appointments = new ArrayList<>();

    public Appointment scheduleAppointment(Customer customer, Car car, LocalDateTime timeSlot) {
        for (Appointment a : appointments) {
            if (a.getTimeSlot().equals(timeSlot)) {
                System.out.println("Time slot already booked.");
                return null;
            }
        }
        Appointment newAppointment = new Appointment(customer, car, timeSlot);
        appointments.add(newAppointment);
        return newAppointment;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }
}
