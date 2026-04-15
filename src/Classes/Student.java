package Classes;
import java.util.ArrayList;

public class Student extends Person {
    public String level;
    public String department;
    public ArrayList<Event> registeredEvents;

    public Student(int id, String name, String email, String level, String department) {
        super(id, name, email);
        this.level = level;
        this.department = department;
        this.registeredEvents = new ArrayList<>();
    }

    public void mainTest() {
        System.out.println(this.toString());
    }

    public void addEvent(Event event) {
        registeredEvents.add(event);
    }

    public void removeEvent(Event event) {
        registeredEvents.remove(event);
    }

    // Checks if the new event overlaps in time with any already registered events on the same date
    public boolean hasConflict(Event newEvent) {
        for (Event e : registeredEvents) {
            if (e.date.equals(newEvent.date)) {
                if (newEvent.startHour < e.endHour && newEvent.endHour > e.startHour) {
                    System.out.println("Schedule conflict for " + this.name + " between " + e.title + " and " + newEvent.title);
                    return true;
                }
            }
        }
        return false;
    }

    public void displayMyEvents() {
        System.out.println("Events for " + name + ":");
        for (Event e : registeredEvents) {
            System.out.println("- " + e.title + " (" + e.date + ")");
        }
    }

    @Override
    public String toString() {
        return super.toString() + "\nLevel: " + level + ", Department: " + department;
    }
}