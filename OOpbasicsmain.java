/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class OOpbasicsmain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // -----------------------
        // Activity 1
        // -----------------------
        System.out.println("=== ACTIVITY 1: Student Class ===");
        Student s1 = new Student("mamac", 20, 89.5);
        Student s2 = new Student("papac", 21, 92.0);
        s1.displayInfo();
        s2.displayInfo();

        // -----------------------
        // Activity 2
        // -----------------------
        System.out.println("\n=== ACTIVITY 2: Encapsulation ===");
        StudentEncapsulated s3 = new StudentEncapsulated("pogi", 19, 85.0);
        s3.displayInfo();
        s3.setGrade(90.5);
        System.out.println("updated grade for " + s3.getName() + ": " + s3.getGrade());

        // -----------------------
        // Activity 3
        // -----------------------
        System.out.println("\n=== ACTIVITY 3: Vehicle Class ===");
        Vehicle car = new Vehicle("lambo", "raptor", 600.0);
        Vehicle motorcycle = new Vehicle("Honda", "wave", 500.0);
        car.displayStatus();
        car.accelerate(20);
        car.displayStatus();
        motorcycle.displayStatus();
        motorcycle.accelerate(15);
        motorcycle.displayStatus();

        // -----------------------
        // Activity 4
        // -----------------------
        System.out.println("\n=== ACTIVITY 4: Bank Account Simulation ===");
        BankAccount acc = new BankAccount("Papa mama", 1000.0);
        acc.displayBalance();
        acc.deposit(500.0);
        acc.withdraw(200.0);
        acc.displayBalance();

        // -----------------------
        // Activity 5
        // -----------------------
        System.out.println("\n=== ACTIVITY 5: Circle Geometry ===");
        circle c1 = new circle(50.0);
        circle c2 = new circle(70.5);
        c1.displayDetails();
        c2.displayDetails();

        input.close();
    }
}

    
    
