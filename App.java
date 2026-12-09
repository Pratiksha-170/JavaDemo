public class Ticket {
    String ticketId;
    String applicationName;
    int priority;

    // Constructor
    public Ticket(String ticketId, String applicationName, int priority) {
        this.ticketId = ticketId;
        this.applicationName = applicationName;
        this.priority = priority;
    }

    public void display() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Application Name: " + applicationName);
        System.out.println("Priority: P" + priority);
    }

    public static void main(String[] args) {
        Ticket t1 = new Ticket("INC101", "PaymentService", 1);
        t1.display();
    }
}