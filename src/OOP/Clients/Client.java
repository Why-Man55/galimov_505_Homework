package OOP.Clients;

public class Client implements Customer{
    private final int id;

    public Client(int id) {
        this.id = id;
    }
    @Override
    public int getID() {
        return id;
    }
}
