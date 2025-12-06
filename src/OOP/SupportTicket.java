package OOP;

import OOP.Clients.Admin;

public class SupportTicket extends Ticket {
    private int id;
    private int clientID;
    private String massage;
    private int priority;
    private TicketStatus status;

    private int adminID;

    public SupportTicket(int id, int clientID, String massage, int priority){
        this.id = id;
        this.clientID = clientID;
        this.massage = massage;
        if ((1 <= priority) && (priority <= 5)){
            this.priority = priority;
        } else {
            this.priority = 1;
        }
        status = TicketStatus.WAITING;
    }

    public void openTicket(Admin adminID) {
        if (status == TicketStatus.WAITING) {
            status = TicketStatus.IN_PROCESS;
        } else if (status == TicketStatus.COMPLETE) {
            System.out.println("Заявка уже закрыта!");
        } else {
            System.out.println("Заявка уже в работе!");
        }
        this.adminID = adminID.getID();
    }

    public void closeTicket() {
        if (status == TicketStatus.IN_PROCESS) {
            status = TicketStatus.COMPLETE;
        } else if (status == TicketStatus.COMPLETE) {
            System.out.println("Заявка уже закрыта!");
        } else {
            System.out.println("Заявка еще не в работе!");
        }
    }

    public void changeMessage(int admin, String newMassage){
        if (admin == adminID) {
            massage = newMassage;
        }
    }

    public void changePriority(int admin, int newPriority){
        if (admin == adminID) {
            priority = newPriority;
        }
    }

    public int getId() {
        return id;
    }
    public int getPriority() {
        return priority;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public String readMassage() {
        return massage;
    }
}
