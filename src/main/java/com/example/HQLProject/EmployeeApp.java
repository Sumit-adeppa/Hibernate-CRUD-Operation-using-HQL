package com.example.HQLProject;

import com.example.entity.Employee;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import java.util.List;
import java.util.Scanner;

public class EmployeeApp {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Employee.class).buildSessionFactory();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== EMPLOYEE CRUD MENU =====");
            System.out.println("1. Create Employee");
            System.out.println("2. Read All Employees");
            System.out.println("3. Read Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> createEmployee(factory, sc);
                case 2 -> readAll(factory);
                case 3 -> readById(factory, sc);
                case 4 -> updateEmployee(factory, sc);
                case 5 -> deleteEmployee(factory, sc);
                case 6 -> {
                    factory.close();
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    // ================= CREATE =================
    static void createEmployee(SessionFactory factory, Scanner sc) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("Salary: ");
        Double salary = sc.nextDouble();

        System.out.print("Designation: ");
        String designation = sc.next();

        System.out.print("Department: ");
        String department = sc.next();

        Employee emp = new Employee(name, salary, designation, department);
        session.persist(emp);

        tx.commit();
        session.close();

        System.out.println("Employee added successfully.");
    }

    // ================= READ ALL =================
    static void readAll(SessionFactory factory) {
        Session session = factory.openSession();

        List<Employee> list =
                session.createQuery("FROM Employee", Employee.class).list();

        list.forEach(System.out::println);

        session.close();
    }

    // ================= READ BY ID =================
    static void readById(SessionFactory factory, Scanner sc) {
        Session session = factory.openSession();

        System.out.print("Employee ID: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);

        System.out.println(emp != null ? emp : "Employee not found.");

        session.close();
    }

    // ================= UPDATE =================
    static void updateEmployee(SessionFactory factory, Scanner sc) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Employee ID: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);

        if (emp == null) {
            System.out.println("Employee not found.");
        } else {
            System.out.print("New Salary: ");
            emp.setSalary(sc.nextDouble());

            System.out.print("New Department: ");
            emp.setDepartment(sc.next());

            session.merge(emp);
            System.out.println("Employee updated.");
        }

        tx.commit();
        session.close();
    }

    // ================= DELETE =================
    static void deleteEmployee(SessionFactory factory, Scanner sc) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Employee ID: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            session.remove(emp);
            System.out.println("Employee deleted.");
        } else {
            System.out.println("Employee not found.");
        }

        tx.commit();
        session.close();
    }
}
