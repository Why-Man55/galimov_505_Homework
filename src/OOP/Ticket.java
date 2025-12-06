package OOP;

import OOP.Clients.Admin;

abstract class Ticket {
    abstract void openTicket(Admin admin);
    abstract void closeTicket();
    abstract void changePriority(int admin, int newPriority);
    abstract void changeMessage(int admin, String newMassage);
    abstract TicketStatus getStatus();
    abstract String readMassage();
    abstract int getPriority();
    abstract int getId();
}
