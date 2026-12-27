import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Supplier {
    private final String name;
    private final Map<Product, Integer> stock = new HashMap<>();

    public Supplier(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public String getName() {
        return name;
    }

    public void addStock(Product product, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("кол-во > 0");
        stock.merge(Objects.requireNonNull(product), qty, Integer::sum);
    }

    public int supply(Product product, int requestedQty) {
        if (requestedQty < 0) throw new IllegalArgumentException("запрошенное кол-во >= 0");
        int available = stock.getOrDefault(product, 0);
        int shipped = Math.min(available, requestedQty);
        stock.put(product, available - shipped);
        return shipped;
    }
}
