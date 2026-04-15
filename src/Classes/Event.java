package Classes;
import java.util.ArrayList;
import java.time.LocalDate;
public class Event {
    public String code;
    public String title;
    public LocalDate date;
    public int startHour;
    public int endHour;
    public int maxParticipants;
    public Room assignedRoom;
    public ArrayList<Equipment> requiredEquipment;
    public ArrayList<Student> participants;

    public Event(String code, String title, LocalDate date, int startHour, int endHour, int maxParticipants) {
        this.code = code;
        this.title = title;
        this.date = date;
        this.startHour = startHour;
        this.endHour = endHour;
        this.maxParticipants = maxParticipants;
        this.requiredEquipment = new ArrayList<>();
        this.participants = new ArrayList<>();
    }

    public void assignRoom(Room room) {
        this.assignedRoom = room;
    }

    public void addEquipment(Equipment eq, int qty) {
        requiredEquipment.add(eq);
    }

    public boolean isFull() {
        return participants.size() >= maxParticipants;
    }

    public void addParticipant(Student s) {
        participants.add(s);
    }

    public void removeParticipant(Student s) {
        participants.remove(s);
    }

    public void displayDetails() {
        System.out.println("Event Code: " + code);
        System.out.println("Title: " + title);
        System.out.println("Date: " + date);
        System.out.println("Time: " + startHour + "-" + endHour);
        System.out.println("Max Participants: " + maxParticipants);
        System.out.println("Current Participants: " + participants.size());
        System.out.println("Remaining Places: " + (maxParticipants - participants.size()));
    }

    public void displayParticipants() {
        if (participants.isEmpty()) {
            System.out.println("No participants registered yet for " + title + ".");
            return;
        }
        System.out.println("Participants for " + title + ":");
        for (Student s : participants) {
            System.out.println("- " + s.getName());
        }
    }

    public Object getCode() {
        return code;
    }

    public Object getTitle() {
        return title;
    }

    public Object getDate() {
        return date;
    }

    public Object getTime() {
        return startHour + "-" + endHour;
    }

    public Object getRoom() {
        return assignedRoom != null ? assignedRoom.roomNumber : "Not Assigned";
    }

    public Object getMaxParticipants() {
        return maxParticipants;
    }
}