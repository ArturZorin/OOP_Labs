import java.util.Random;

public class Courier extends Worker {
    private final double noShowProbability;
    private Coordinates currentPos;
    private Order currentOrder;
    private long returnSeconds;

    public Courier(String id, String name, Coordinates startPos, double noShowProbability) {
        super(id, name);
        this.currentPos = startPos;
        this.noShowProbability = noShowProbability;
    }

    public boolean attendShift(int hours, Random rng) {
        if (rng.nextDouble() < noShowProbability) {
            addPenalty(500);
            applyPendingPenalty();
            return false;
        }
        startShift(hours);
        return true;
    }

    public void startDelivery(Order order, Coordinates warehousePos) {
        if (!isAvailable()) throw new IllegalStateException("Курьер недоступен");
        double dist = warehousePos.distanceTo(order.getCustomer().getAddress());
        long oneWay = Math.round(dist * 30.0);
        long total = 60L + oneWay + 60L;

        this.currentOrder = order;
        this.returnSeconds = oneWay;
        setBusy(true);
        order.setDeliverySeconds(total);
        order.setStatus(OrderStatus.DELIVERING);
    }

    public void finishDelivery(Coordinates warehousePos) {
        if (currentOrder != null) {
            currentOrder.setStatus(OrderStatus.DELIVERED);
        }
    }

    public void returCourier(Coordinates warehousePos) {
        if (currentOrder != null) {
            currentOrder.setStatus(OrderStatus.RETURNING);
            currentOrder = null;
        }

        setBusy(true);
        this.currentPos = warehousePos;
    }

    public void finishReturn() {
        this.returnSeconds = 0;
        setBusy(false);
    }

    public long getReturnSeconds() {
        return returnSeconds;
    }

    public Coordinates getCurrentPos() {
        return currentPos;
    }
}
