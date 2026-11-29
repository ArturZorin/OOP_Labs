package modern;

import products.Table;

public class ModernTable extends Table {
    private boolean hasExtendableFunction;
    private boolean hasGlassTop;
    private boolean hasCableChannel;

    public ModernTable(int seatsCount, int maxLoad, boolean isOccupied, double length, double width,
                       boolean hasExtendableFunction, boolean hasGlassTop, boolean hasCableChannel) {
        super(seatsCount, maxLoad, isOccupied, length, width);
        this.hasExtendableFunction = hasExtendableFunction;
        this.hasGlassTop = hasGlassTop;
        this.hasCableChannel = hasCableChannel;
    }

    //реализация методов абстрактного класса
    @Override
    public String getStyleName() {
        return "modern";
    }

    @Override
    public double calculateDurabilityIndex() {
        double durabilityIndex = 1.0;

        if (this.hasGlassTop) {
            durabilityIndex = 1.0;
        } else {
            durabilityIndex = 1.5;
        }
        if (this.hasExtendableFunction) {
            durabilityIndex -= 0.2;
        }
        
        return durabilityIndex;
    }

    //геттеры и сеттеры
    public boolean getHasExtendableFunction() {
        return hasExtendableFunction;
    }

    public void setHasExtendableFunction(boolean hasExtendableFunction) {
        this.hasExtendableFunction = hasExtendableFunction;
    }

    public boolean getHasGlassTop() {
        return hasGlassTop;
    }

    public void setHasGlassTop(boolean hasGlassTop) {
        this.hasGlassTop = hasGlassTop;
    }

    public boolean getHasCableChannel() {
        return hasCableChannel;
    }

    public void setHasCableChannel(boolean hasCableChannel) {
        this.hasCableChannel = hasCableChannel;
    }
    


    //собственные методы класса
    public void extendTable() {
        if (this.hasExtendableFunction) {
            setSeatsCount(getSeatsCount() + 2);
            System.out.println("The modern table extended! Now it has " + (getSeatsCount() + 2) + " seats");
        } else {
            System.out.println("This modern table has not extendable function!");
        }
    }

    public void routeCables() {
        if (this.hasCableChannel) {
            System.out.println("The cables routed in modern table!");
        } else {
            System.out.println("This modern table has not cable channel!");
        }
    }
}
