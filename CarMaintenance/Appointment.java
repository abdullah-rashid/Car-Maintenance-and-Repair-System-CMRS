package carMaintenance;

import java.time.LocalDateTime;

public class Appointment {
    private Customer customer;
    private Car car;
    private LocalDateTime timeSlot;
    private Service service;

    public Appointment(Customer customer, Car car, LocalDateTime timeSlot) {
        this.customer = customer;
        this.car = car;
        this.timeSlot = timeSlot;
        this.service = new Service();
    }

    public LocalDateTime getTimeSlot() {
        return timeSlot;
    }

    public Service getService() {
        return service;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Car getCar() {
        return car;
    }
}
