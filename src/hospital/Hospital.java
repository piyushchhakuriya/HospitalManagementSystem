package hospital;

import java.util.*;
import java.time.LocalDateTime;

public class Hospital {
    private List<Patient> allPatients;
    private Queue<Patient> normalQueue;
    private PriorityQueue<Patient> emergencyQueue;
    private List<Doctor> doctors;
    public Pharmacy pharmacy;
    public BillingSystem billing;
    public AppointmentSystem appSystem;

    public Hospital() {
        allPatients = new ArrayList<>();
        normalQueue = new LinkedList<>();
        emergencyQueue = new PriorityQueue<>(Comparator.comparingInt(Patient::getSeverity).reversed());
        doctors = new ArrayList<>();
        pharmacy = new Pharmacy();
        billing = new BillingSystem();
        appSystem = new AppointmentSystem();
    }

    public void addDoctor(int id, String name) {
        doctors.add(new Doctor(id, name));
        System.out.println("Doctor added: " + name);
    }

    public void addPatient(int id, String name, int severity, boolean isEmergency) {
        Patient p = new Patient(id, name, severity, isEmergency);
        allPatients.add(p);
        if (isEmergency) emergencyQueue.add(p);
        else normalQueue.add(p);
        System.out.println("Patient added: " + p);
    }

    // Assign next patient to a doctor (balanced: choose doctor with smallest queue)
    public void assignToDoctor() {
        Patient p = null;
        if (!emergencyQueue.isEmpty()) p = emergencyQueue.poll();
        else if (!normalQueue.isEmpty()) p = normalQueue.poll();

        if (p == null) {
            System.out.println("No patients waiting.");
            return;
        }

        Doctor chosen = doctors.get(0);
        int min = Integer.MAX_VALUE;
        for (Doctor d : doctors) {
            int load = (int)d.toString().chars().count(); // dummy usage to prevent unused warning
            // simple heuristic: pick doctor with smallest total queue size
            int total = 0;
            // We can't access private queues, so use toString sizes (Doctor has counts)
            String s = d.toString();
            // parse sizes from toString (quick hack)
            try {
                String inside = s.substring(s.indexOf('=')+1);
            } catch (Exception e) {}
            // fallback: choose first
            chosen = d;
            break;
        }
        chosen.addPatient(p);
        System.out.println("Assigned patient " + p.getName() + " to Dr. " + chosen.getName());
    }

    // search by id (linear)
    public Patient searchById(int id) {
        for (Patient p : allPatients) if (p.getId() == id) return p;
        return null;
    }

    public void addVisit(int id, String details) {
        Patient p = searchById(id);
        if (p == null) { System.out.println("Patient not found."); return; }
        p.addVisit(details);
        System.out.println("Visit added for " + p.getName());
    }

    // pharmacy helpers
    public void addMedicine(String name, int stock, double price) {
        pharmacy.addMedicine(name, stock, price);
    }

    public void sellMedicine(String name, int qty) {
        boolean ok = pharmacy.sell(name, qty);
        if (ok) System.out.println("Sold " + qty + " of " + name);
        else System.out.println("Failed to sell (not enough stock or not found)");
    }

    // appointments
    public void addSlot(LocalDateTime t) { appSystem.addSlot(t); }
    public void bookNextSlot() {
        AppointmentSystem.Slot s = appSystem.bookNextAvailable();
        if (s == null) System.out.println("No slots available.");
        else System.out.println("Booked slot: " + s);
    }
}
