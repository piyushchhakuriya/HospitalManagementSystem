/*Patient → Doctor → Hospital → AppointmentSystem → BillingSystem → Medicine → Pharmacy → Main ? */



package hospital;

import java.util.Scanner;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hospital hospital = new Hospital();

        // Seed data
        hospital.addDoctor(1, "Dr. Singh");
        hospital.addDoctor(2, "Dr. Sharma");
        hospital.addMedicine("Paracetamol", 100, 0.5);
        hospital.addMedicine("Amoxicillin", 50, 1.2);
        hospital.addPatient(1, "Alice", 2, true);
        hospital.addPatient(2, "Bob", 0, false);
        hospital.addPatient(3, "Charlie", 5, true);

        System.out.println("=== Advanced Hospital Management System (Console) ===");

        while (true) {
            System.out.println("\n1.Add Patient  2.Assign to Doctor  3.Add Visit  4.Search Patient  5.Billing  6.Undo Last Payment  7.Add Medicine  8.Sell Medicine  9.Add Slot  10.Book Slot  11.Show Pharmacy  0.Exit");
            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());
            if (ch == 0) break;
            try {
                switch (ch) {
                    case 1 -> {
                        System.out.print("id name severity isEmergency(true/false): ");
                        String[] parts = sc.nextLine().split(" ");
                        hospital.addPatient(Integer.parseInt(parts[0]), parts[1], Integer.parseInt(parts[2]), Boolean.parseBoolean(parts[3]));
                    }
                    case 2 -> hospital.assignToDoctor();
                    case 3 -> {
                        System.out.print("patientId details: ");
                        String[] p = sc.nextLine().split(" ", 2);
                        hospital.addVisit(Integer.parseInt(p[0]), p[1]);
                    }
                    case 4 -> {
                        System.out.print("patientId: ");
                        int id = Integer.parseInt(sc.nextLine());
                        Patient pt = hospital.searchById(id);
                        System.out.println(pt == null ? "Not found" : pt + " history=" + pt.getHistory());
                    }
                    case 5 -> {
                        System.out.print("patientId amount: ");
                        String[] t = sc.nextLine().split(" ");
                        hospital.billing.pay(Integer.parseInt(t[0]), Double.parseDouble(t[1]));
                    }
                    case 6 -> hospital.billing.undoLast();
                    case 7 -> {
                        System.out.print("name stock price: ");
                        String[] t = sc.nextLine().split(" ");
                        hospital.addMedicine(t[0], Integer.parseInt(t[1]), Double.parseDouble(t[2]));
                    }
                    case 8 -> {
                        System.out.print("name qty: ");
                        String[] t = sc.nextLine().split(" ");
                        hospital.sellMedicine(t[0], Integer.parseInt(t[1]));
                    }
                    case 9 -> {
                        System.out.print("YYYY-MM-DDTHH:MM (e.g. 2025-09-10T09:30): ");
                        String s = sc.nextLine();
                        hospital.addSlot(LocalDateTime.parse(s));
                    }
                    case 10 -> hospital.bookNextSlot();
                    case 11 -> hospital.pharmacy.inorderPrint();
                    default -> System.out.println("Invalid");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
        System.out.println("Goodbye!");
    }
}
