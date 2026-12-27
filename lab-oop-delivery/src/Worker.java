import java.util.Objects;

public abstract class Worker {
    private final String id;
    private final String name;
    private final int hourlyRate = 300;
    private int shiftHours;
    private boolean onShift;
    private boolean busy;
    private int balance;
    private int penalty;

    protected Worker(String id, String name) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
    }

    public String getId() {
        return id; 
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public int getPenalty() {
        return penalty;
    }

    public boolean isOnShift() {
        return onShift;
    }

    public boolean isAvailable() {
        return onShift && !busy;
    }

    public void startShift(int hours) {
        if (hours <= 0) throw new IllegalArgumentException("hours > 0");
        this.shiftHours = hours;
        this.onShift = true;
        this.busy = false;
    }

    public void endShift() {
        if (!onShift) {
            return;
        }
        int earned = shiftHours * hourlyRate;
        int net = earned - penalty;
        balance += net;
        penalty = 0;
        shiftHours = 0;
        onShift = false;
        busy = false;
    }

    public void addPenalty(int amount) {
        if (amount > 0) {
            penalty += amount;
        }
    }

    public void applyPendingPenalty() {
        if (penalty > 0) {
            balance -= penalty;
            penalty = 0;
        }
    }

    protected void setBusy(boolean busy) { 
        this.busy = busy; 
    }

    public boolean isBusy() {
        return busy;
    }
}
