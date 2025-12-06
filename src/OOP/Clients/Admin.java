package OOP.Clients;

public class Admin implements Customer{
    private final int adminId;
    public Admin(int id) {
        adminId = id;
    }

    @Override
    public int getID() {
        return adminId;
    }
}
