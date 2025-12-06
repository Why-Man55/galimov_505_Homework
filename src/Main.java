import OOP.Clients.Client;
import OOP.TicketsBase;
import OOP.TicketBaseImpl;

public class Main
{
    public static void main(String[] args) {
        Client client = new Client(100001);
        TicketsBase base = new TicketsBaseImpl();
    }
}