package OOP;

import OOP.Clients.Admin;

public class VIPTicket extends SupportTicket {

    public VIPTicket(int id, int clientID, String massage, int priority) {
        super(id, clientID, massage, priority);
    }

    @Override
    public int getId() {
        return super.getId();
    }

    @Override
    public int getPriority() {
        return super.getPriority();
    }

    @Override
    public String readMassage() {
        return super.readMassage();
    }

    @Override
    public TicketStatus getStatus() {
        return super.getStatus();
    }

    @Override
    public void changeMessage(int admin, String newMassage) {
        super.changeMessage(admin, newMassage);
    }

    @Override
    public void changePriority(int admin, int newPriority) {
        super.changePriority(admin, newPriority);
    }

    @Override
    public void closeTicket() {
        super.closeTicket();
    }

    @Override
    public void openTicket(Admin admin) {
        super.openTicket(admin);
    }

    public void escalate(Admin admin){
        super.changeMessage(admin.getID(), "СРОЧНО!!!" + super.readMassage());
        super.changePriority(admin.getID(), 5);
    }
}
