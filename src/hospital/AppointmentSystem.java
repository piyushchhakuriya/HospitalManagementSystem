package hospital;

import java.util.PriorityQueue;
import java.util.Comparator;
import java.time.LocalDateTime;

// Min-heap of slots: earliest LocalDateTime first
public class AppointmentSystem {
    private PriorityQueue<Slot> slots;

    public AppointmentSystem() {
        slots = new PriorityQueue<>(Comparator.comparing(s -> s.time));
    }

    public void addSlot(LocalDateTime time) {
        slots.add(new Slot(time));
    }

    public Slot bookNextAvailable() {
        return slots.poll();
    }

    public static class Slot {
        public LocalDateTime time;
        public Slot(LocalDateTime t) { this.time = t; }
        public String toString() { return time.toString(); }
    }
}
