import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class Order {
    private final String id;
    private final User customer;
    private final Map<Product, Integer> items = new LinkedHashMap<>();
    private OrderStatus status = OrderStatus.CREATED;
    private long pickingSeconds;
    private long deliverySeconds;

    public Order(String id, User customer) {
        this.id = Objects.requireNonNull(id);
        this.customer = Objects.requireNonNull(customer);
    }

    public void addItem(Product product, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("quantity > 0");
        items.merge(Objects.requireNonNull(product), quantity, Integer::sum);
    }

    public String getId() { return id; }

    public Map<Product, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public User getCustomer() { 
        return customer;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public long getPickingSeconds() {
        return pickingSeconds; 
    }

    public void setPickingSeconds(long seconds) {
        this.pickingSeconds = seconds;
    }

    public long getDeliverySeconds() {
        return deliverySeconds;
    }

    public void setDeliverySeconds(long seconds) {
        this.deliverySeconds = seconds;
    }

    public long calculatePickingSeconds() {
        return items.size() * 45L;
    }

    public long calculatePickingSeconds(int uniqueItemsCount) {
        return uniqueItemsCount * 45L;
    }
}
