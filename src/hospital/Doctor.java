package hospital;

import java.util.LinkedList;
import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Comparator;

/**
 * Represents a doctor managing patients with separate queues for normal and emergency cases.
 */
public class Doctor {
    private int id;              // Unique identifier for the doctor
    private String name;         // Doctor's name

    // Queue for normal patients, served in FIFO order
    private Queue<Patient> normalQueue;

    // Priority queue for emergency patients, prioritized by severity (higher severity first)
    private PriorityQueue<Patient> emergencyQueue;

    /**
     * Constructs a new Doctor with given ID and name.
     * Initializes normal and emergency queues.
     *
     * @param id    Unique identifier for the doctor
     * @param name  Doctor's name
     */
    public Doctor(int id, String name) {
        this.id = id;
        this.name = name;
        this.normalQueue = new LinkedList<>();
        // PriorityQueue uses comparator to order patients by severity in descending order
        this.emergencyQueue = new PriorityQueue<>(Comparator.comparingInt(Patient::getSeverity).reversed());
    }

    /**
     * Gets the doctor's ID.
     *
     * @return the doctor ID
     */
    public int getId() { return id; }

    /**
     * Gets the doctor's name.
     *
     * @return the doctor name
     */
    public String getName() { return name; }

    /**
     * Adds a patient to the appropriate queue based on emergency status.
     *
     * @param p the patient to add
     */
    public void addPatient(Patient p) {
        if (p.isEmergency()) {
            emergencyQueue.add(p);
        } else {
            normalQueue.add(p);
        }
    }

    /**
     * Treats the next patient based on priority.
     * Emergency patients (higher severity first) are treated before normal patients.
     *
     * @return the next patient to treat, or null if no patients are waiting
     */
    public Patient treatNext() {
        if (!emergencyQueue.isEmpty()) {
            return emergencyQueue.poll();
        }
        if (!normalQueue.isEmpty()) {
            return normalQueue.poll();
        }
        return null; // No patients in either queue
    }

    /**
     * Returns a string representation of the doctor and queue sizes.
     *
     * @return formatted string with doctor info and queue lengths
     */
    @Override
    public String toString() {
        return String.format("Doctor{id=%d, name='%s', normal=%d, emergency=%d}",
                id, name, normalQueue.size(), emergencyQueue.size());
    }
}
