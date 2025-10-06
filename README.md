# 🚗 Car Maintenance and Repair System (CMR System)

## 🧠 Overview
The **Car Maintenance and Repair System (CMR System)** is a Java-based application designed to manage customers, appointments, diagnostics, and services for a car maintenance business.  
It integrates **object-oriented programming principles**, **design patterns**, and **unit testing** to ensure modularity, maintainability, and scalability.

This project demonstrates the use of **Factory**, **Strategy**, and **Facade** design patterns while adhering to **SOLID principles** and **clean code practices**.  
A detailed explanation of the system design, patterns, and testing approach is included in the accompanying Word document.

---

## ✨ Features
- Customer management and registration  
- Appointment scheduling and validation  
- Discount system for different customer types (Staff, Fleet, Private)  
- Diagnostic reports and service tracking  
- Role-based functionality (Mechanic, Technician, Front Desk)  
- Automated testing using **JUnit 5**

---

## 🧩 Design Patterns Implemented
### 🏭 Factory Pattern
Implemented through **`CustomerFactory`**, which creates different types of customers (`PrivateCustomer`, `FleetCustomer`, `StaffCustomer`) without modifying the main logic.

### 🎛️ Strategy Pattern
Used for handling discounts with the **`DiscountStrategy`** interface and its implementations (`NoDiscount`, `FleetDiscount`, `StaffDiscount`).

### 🧰 Facade Pattern
The **`CMRSystemFacade`** simplifies interactions between subsystems (appointments, diagnostics, and reports), providing a single interface for the main application.

---

## 🧱 SOLID Principles
- **S**ingle Responsibility: Each class has one well-defined purpose.  
- **O**pen/Closed: New features like customer types or discounts can be added without modifying existing code.  
- **L**iskov Substitution: Subclasses fully replace their base types.  
- **I**nterface Segregation: Interfaces expose only relevant methods.  
- **D**ependency Inversion: High-level modules depend on abstractions, not concrete classes.

---

## 🧪 Testing
Automated testing is implemented using **JUnit 5**.  
Test classes include:
- `CustomerTest.java` — tests discount strategies.  
- `AppointmentTest.java` — validates scheduling and conflict handling.  
- `RoleFunctionalityTest.java` — checks mechanic, technician, and front desk operations.

Each test uses assertions such as:
```java
assertEquals(25.0, staff.getDiscountedPrice(50.0), 0.01);
assertNotNull(appointment);
assertThrows(Exception.class, () -> scheduler.schedule(...));
