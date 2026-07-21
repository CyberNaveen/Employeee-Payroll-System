# Employee Management & Payroll System 💼🚀

A console-based Java application designed to manage employee records and automate monthly payroll calculations. This project was built to demonstrate fundamental **Object-Oriented Programming (OOP)** concepts and **Low-Level Design (LLD)** principles.

---

## 🛠️ Key Design & Architecture Features

*   **Runtime Polymorphism:** Uses a base abstract `Employee` class with specialized implementations (`FullTimeEmployee` and `PartTimeEmployee`). The payroll engine automatically calculates salaries at runtime based on the object type without hardcoding conditions.
*   **Encapsulation:** Protects sensitive data (like base salary and hourly rates) using strict private access modifiers, accessible only via secure getters and setters.
*   **Scalability & Open-Closed Principle:** The payroll calculation logic is loosely coupled. Adding new employee types (e.g., `ContractEmployee`, `CommissionEmployee`) requires zero changes to the core payroll processing loop.

---

## 🎮 Features & Operations Implemented

The system provides a fully functioning terminal interface supporting 7 core operations:
1.  **Add New Employee Details:** Supports onboarding both full-time (fixed salary) and part-time (hourly wage × hours worked) workers.
2.  **View Employee:** Retrieve individual profile information using a unique identifier.
3.  **Update Employee:** Modify existing employee data fields on the fly.
4.  **Delete Employee:** Remove an employee entirely from the active management matrix.
5.  **Calculate Payroll:** Automatically compute and display payroll summaries across all worker categories.
6.  **List All Employees:** Display an organized roster of every employee currently stored in the system.
7.  **Exit:** Gracefully terminate the application and close terminal resources.

---

## 🚀 Getting Started

### Prerequisites
*   Java Development Kit (JDK) 8 or higher installed.
*   A terminal, command prompt, or any Java-supported IDE (IntelliJ IDEA, Eclipse, VS Code).

### How to Run the Project

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd Employeee-Payroll-System
   ```

2. **Compile the Java source files:**
   ```bash
   javac Main.java
   ```

3. **Execute the application:**
   ```bash
   java Main
   ```

---
