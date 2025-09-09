// java -cp src hospital.Main

package hospital;

import java.util.LinkedList;

/**
 * Represents a patient in a hospital system.
 */
public class Patient {
    private int id;                       // Unique identifier for the patient
    private String name;                 // Patient's full name
    private int severity;               // Severity level of the patient's condition (e.g., 1-10)
    private boolean isEmergency;        // True if the patient is in an emergency situation
    private LinkedList<String> history; // A list of previous visit details or medical history

    /**
     * Constructs a new Patient object with the given parameters.
     *
     * @param id           Unique ID for the patient
     * @param name         Name of the patient
     * @param severity     Severity level of the condition
     * @param isEmergency  Whether the case is an emergency
     */
    public Patient(int id, String name, int severity, boolean isEmergency) {
        this.id = id;
        this.name = name;
        this.severity = severity;
        this.isEmergency = isEmergency;
        this.history = new LinkedList<>();
    }

    /**
     * Gets the patient's ID.
     * @return the patient ID
     */
    public int getId() { return id; }

    /**
     * Gets the patient's name.
     * @return the patient name
     */
    public String getName() { return name; }

    /**
     * Gets the severity of the patient's condition.
     * @return severity level
     */
    public int getSeverity() { return severity; }

    /**
     * Checks if the case is an emergency.
     * @return true if emergency, false otherwise
     */
    public boolean isEmergency() { return isEmergency; }

    /**
     * Gets the patient's medical history.
     * @return LinkedList of visit details
     */
    public LinkedList<String> getHistory() { return history; }

    /**
     * Adds a visit detail to the patient's history.
     * @param details Description of the visit
     */
    public void addVisit(String details) {
        history.add(details);
    }

    /**
     * Returns a string representation of the patient.
     * @return formatted string with patient info
     */
    @Override
    public String toString() {
        return String.format("Patient{id=%d, name='%s', severity=%d, emergency=%b}", id, name, severity, isEmergency);
    }
}
