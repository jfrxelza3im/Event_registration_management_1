package Classes;

public class Registration {
    public int registrationId;
    public String date;
    public String status;
    public Student student;
    public Event event;

    public Registration(int registrationId, String date, String status, Student student, Event event) {
        this.registrationId = registrationId;
        this.date = date;
        this.status = status;
        this.student = student;
        this.event = event;
    }

    public void confirmRegistration() {
        if (event.isFull()) {
            System.out.println("Event " + event.title + " is full.");
            this.status = "Failed (Full)";
            return;
        }
        if (student.hasConflict(event)) {
            this.status = "Failed (Conflict)";
            return;
        }

        // If neither full nor conflicting, confirm the registration
        this.status = "Confirmed";
        event.addParticipant(student);
        student.addEvent(event);
        System.out.println(student.getName() + " registered successfully in " + event.title);
    }

    public void cancelRegistration() {
        if (this.status.equals("Confirmed")) {
            this.status = "Cancelled";
            event.removeParticipant(student);
            student.removeEvent(event);
            System.out.println(student.getName() + "'s registration for " + event.title + " has been cancelled.");
        }
    }

    public void displayRegistration() {
        System.out.println("Registration ID: " + registrationId + " | Student: " + student.getName() +
                " | Event: " + event.title + " | Status: " + status);
    }

    public Object getRegId() {
        return registrationId;
    }

    public Object getStudentName() {
        return student.getName();
    }

    public Object getEventTitle() {
        return event.title;
    }

    public Object getDate() {
        return date;
    }

    public Object getStatus() {
        return status;
    }
}
