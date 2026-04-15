package Classes;
import java.util.ArrayList;

public class Organizer extends Person {
    public String clubName;
    public ArrayList<Event> managedEvents;

    public Organizer(int id, String name, String email, String clubName) {
        super(id, name, email);
        this.clubName = clubName;
        this.managedEvents = new ArrayList<>();
    }

    public void mainTest() {
        System.out.println(this.toString());
    }

    public void createEvent(Event e) {
        managedEvents.add(e);
    }

    public void displayManagedEvents() {
        System.out.println("Events managed by " + name + ":");
        for (Event e : managedEvents) {
            System.out.println("- " + e.title);
        }
    }

    @Override
    public String toString() {
        return super.toString() + "\nClub: " + clubName;
    }
}