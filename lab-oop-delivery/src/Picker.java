public class Picker extends Worker {
    private Order currentOrder;

    public Picker(String id, String name) {
        super(id, name);
    }

    public void startPicking(Order order, int uniqueItemsCount) {
        if (!isAvailable()) throw new IllegalStateException("Сборщик недоступен");
        currentOrder = order;
        setBusy(true);
        order.setPickingSeconds(order.calculatePickingSeconds(uniqueItemsCount));
        order.setStatus(OrderStatus.PICKING);
    }

    public void finishPicking() {
        currentOrder = null;
        setBusy(false);
    }
}
