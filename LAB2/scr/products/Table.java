package products;

public abstract class Table {
    private int seatsCount;
    private int maxLoad;
    private boolean isOccupied;
    private double length;
    private double width;

    public Table(int seatsCount, int maxLoad, boolean isOccupied, double length, double width) {
        this.seatsCount = seatsCount;
        this.maxLoad = maxLoad;
        this.isOccupied = isOccupied;
        this.length = length;
        this.width = width;
    }

    public abstract String getStyleName(); //реализую у каждого класса по своему
    public abstract double calculateDurabilityIndex();

    //общие методля для всех классов с одинаковой реализацией
    public void occupyTable() {
        if (isOccupied) {
            System.out.println("Table is already occupied!");
        } else {
            System.out.println("The " + getStyleName() + " table is occupied now.");
            isOccupied = true;
        }
    }

    public void freeTable() {
        if (isOccupied) {
            System.out.println("The " + getStyleName() + " table is free now!");
            isOccupied = false;
        } else {
            System.out.println("The table is already empty!");
        }
    }

    public double calculateArea() {
        return (this.length) * (this.width);
    }



    
    //геттеры и  сеттеры
    public int getSeatsCount() {
        return seatsCount;
    }

    public void setSeatsCount(int seatsCount) {
        this.seatsCount = seatsCount;
    }

    public int getMaxLoad() {
        return maxLoad;
    }

    public void setMaxLoad(int maxLoad) {
        this.maxLoad = maxLoad;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }
}
