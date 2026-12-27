public class Coordinates {
    private final int x;
    private final int y;

    public Coordinates(int x, int y) {
        if (x < 1 || x > 100 || y < 1 || y > 100) {
            throw new IllegalArgumentException("Координаты должны быть от 1 до 100");
        }
        
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public double distanceTo(Coordinates other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.hypot(dx, dy);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
