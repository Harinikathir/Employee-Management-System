package com;

import java.util.List;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class MainClass {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();

        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your Choice: ");

            choice = sc.nextInt();
            switch (choice) {

                case 1:
                    em.getTransaction().begin();
                    Employee e = new Employee();
                    System.out.print("Enter Id: ");
                    e.setId(sc.nextInt());
                    
                    System.out.print("Enter Name: ");
                    e.setName(sc.next());
                    
                    System.out.print("Enter Salary: ");
                    e.setSalary(sc.nextDouble());
                    
                    em.persist(e);
                    em.getTransaction().commit();
                    
                    System.out.println("Employee Added!");
                    break;

                case 2:
                    List<Employee> list = em.createQuery("from Employee", Employee.class).getResultList();
                    
                    System.out.println("\n--- Employee List ---");
                    
                    for (Employee emp : list)
                        System.out.println(emp.getId() + " | " + emp.getName() + " | " + emp.getSalary());
                    break;

                case 3:
                    em.getTransaction().begin();
                    System.out.print("Enter Employee ID to Update: ");
                    int uid = sc.nextInt();
                    Employee emp = em.find(Employee.class, uid);

                    if (emp != null) {

                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();
                        emp.setName(newName);

                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();
                        emp.setSalary(newSalary);

                        em.getTransaction().commit();
                        System.out.println("Employee Updated!");
                    } 
                    else {
                        System.out.println("Employee Not Found!");
                        em.getTransaction().rollback();
                    }
                    break;


                case 4:
                    em.getTransaction().begin();
                    System.out.print("Enter Employee ID to Delete: ");
                    int did = sc.nextInt();
                    Employee empDel = em.find(Employee.class, did);
                    
                    if (empDel != null) {
                    	
                        em.remove(empDel);
                        
                        em.getTransaction().commit();
                        System.out.println("Employee Deleted!");
                    }
                    else {
                        System.out.println("Employee Not Found!");
                        em.getTransaction().rollback();
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
        em.close();
        emf.close();
    }
}
