package OOP;

public class TicketBaseImpl implements TicketsBase {

    //ХОТЕЛ СЕЛАТЬ БАЗУ БИЛЕТОВ С АВТО РАСПРЕДЕЛЕНИЕМ ID

    private Ticket[] tickets;
    private VIPTicket[] vipTickets;
    @Override
    public int addTicket(Ticket ticket) {
        return 0;
    }

    @Override
    public int getTicket(int id) {
        return 0;
    }

    @Override
    public void makeVIP(int id) {
    }
}

