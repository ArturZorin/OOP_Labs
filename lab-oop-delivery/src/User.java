
public class User {
    private final String id;
    private final String name;
    private Coordinates address;

    public User(String id, String name, Coordinates address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Coordinates getAddress() {
        return address;
    }

    public void setAddress(Coordinates address) {
        this.address = address;
    }

    public Order createOrder(String orderId) {
        return new Order(orderId, this);
    }

    public boolean wantsToCancelOnMissing(boolean hasMissing) {
        return hasMissing;
    }
}
