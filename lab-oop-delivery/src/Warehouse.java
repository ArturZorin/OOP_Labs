import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Warehouse {
    private final String id;
    private final Coordinates location;
    private final LocalTime openTime;
    private final LocalTime closeTime;
    private final boolean is24x7;
    private final Map<Product, Integer> stock = new HashMap<>();
    private final List<Worker> workers = new ArrayList<>();

    public Warehouse(String id, Coordinates location, LocalTime openTime, LocalTime closeTime, boolean is24x7) {
        this.id = id;
        this.location = location;
        this.openTime = openTime;
        this.closeTime = closeTime;
        this.is24x7 = is24x7;
    }

    public String getId() {
        return id;
    }

    public Coordinates getLocation() {
        return location;
    }

    public boolean isOpen(LocalTime now) {
        if (is24x7) {
            return true;
        }

        if (openTime.isBefore(closeTime)) {
            // день
            return !now.isBefore(openTime) && !now.isAfter(closeTime);
        } else {
            // ночь
            return !now.isBefore(openTime) || !now.isAfter(closeTime);
        }
    }

    public void addWorker(Worker worker) {
        workers.add(worker);
    }

    public void replenishFrom(Supplier supplier, Product product, int qty) {
        int shipped = supplier.supply(product, qty);
        stock.merge(product, shipped, Integer::sum);
    }

    public int getStock(Product product) {
        return stock.getOrDefault(product, 0);
    }

    public long estimateSeconds(Order order) {
        double dist = location.distanceTo(order.getCustomer().getAddress());
        return order.calculatePickingSeconds() + 60L + Math.round(dist * 30.0) + 60L;
    }

    public boolean acceptOrder(Order order, LocalTime now, boolean askCancelOnMissing) {
        if (!isOpen(now)) {
            System.out.println("  [Склад " + id + "] ЗАКРЫТ в " + now + ", заказ " + order.getId() + " отклонён.");
            return false;
        }

        if (order.getItems().isEmpty()) {
            System.out.println("  [Склад " + id + "] Заказ " + order.getId() + " пуст.");
            order.setStatus(OrderStatus.CANCELLED);
            return false;
        }

        Map<Product, Integer> availableItems = new HashMap<>();
        boolean hasMissing = false;

        for (var entry : order.getItems().entrySet()) {
            Product p = entry.getKey();
            int wanted = entry.getValue();
            int have = stock.getOrDefault(p, 0);
            if (have < wanted) {
                hasMissing = true;
                System.out.println("  [Склад " + id + "] Не хватает товара " + p.getName()
                        + ": нужно " + wanted + ", есть " + have);
            }
            int take = Math.min(have, wanted);
            if (take > 0) {
                availableItems.put(p, take);
            } 
        }

        if (hasMissing && askCancelOnMissing && order.getCustomer().wantsToCancelOnMissing(true)) {
            System.out.println("  [Склад " + id + "] Клиент отменил заказ " + order.getId() + " из-за нехватки товаров.");
            order.setStatus(OrderStatus.CANCELLED);
            return false;
        }

        if (availableItems.isEmpty()) {
            System.out.println("  [Склад " + id + "] Нет ни одного товара из заказа " + order.getId() + ".");
            order.setStatus(OrderStatus.CANCELLED);
            return false;
        }

        Picker picker = findFreePicker();
        Courier courier = findFreeCourier();
        if (picker == null || courier == null) {
            System.out.println("  [Склад " + id + "] Нет свободных сотрудников (сборщик=" + (picker != null) + ", курьер=" + (courier != null) + ").");
            return false;
        }

        for (var entry : availableItems.entrySet()) {
            stock.put(entry.getKey(), stock.get(entry.getKey()) - entry.getValue());
        }

        picker.startPicking(order, availableItems.size());
        System.out.println("  [Сборщик " + picker.getName() + "] Собрал заказ " + order.getId() + " (" + availableItems.size() + " уник. поз., " + order.getPickingSeconds() + " сек)");
        picker.finishPicking();

        courier.startDelivery(order, location);
        System.out.println("  [Курьер " + courier.getName() + "] Выехал с заказом " + order.getId() + " (всего " + order.getDeliverySeconds() + " сек, возврат " + courier.getReturnSeconds() + " сек)");
        return true;
    }

    private Picker findFreePicker() {
        for (Worker w : workers) {
            if (w instanceof Picker p && p.isAvailable()) {
                return p;
            } 
        }
        return null;
    }

    private Courier findFreeCourier() {
        for (Worker w : workers) {
            if (w instanceof Courier c && c.isAvailable()) return c;
        }
        return null;
    }
}
