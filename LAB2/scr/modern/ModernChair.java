package modern;

import products.Chair;

public class ModernChair extends Chair{
    private boolean hasGlass;
    private boolean hasLiftFunction;
    private int maxTiltAngle;

    public ModernChair(String sitAndBackColor, String legsColor, boolean isSoftSit, boolean isSoftBack,
                       boolean hasGlass, boolean hasLiftFunction, int maxTiltAngle) {
        super(sitAndBackColor, legsColor, isSoftSit, isSoftBack);
        this.hasGlass = hasGlass;
        this.hasLiftFunction = hasLiftFunction;
        this.maxTiltAngle = maxTiltAngle;
    }

    //реализация методов абстрактного класса
    @Override 
    public String getStyleName() {
        return "modern";
    }

    @Override
    public double calculateComfortIndex() {
        double comfortIndex = 4.0;

        if (isSoftSit()) {
            comfortIndex += 2.0;
        }

        if (isSoftBack()) {
            comfortIndex += 2.0;
        }

        if (this.hasLiftFunction) {
            comfortIndex *= 1.2;
        } else {
            comfortIndex *= 0.8;
        }

        if (this.hasGlass) {
            comfortIndex *= 0.9;
        } else {
            comfortIndex *= 1.0;
        }

        comfortIndex = comfortIndex + Math.min(this.maxTiltAngle, 60) * 0.05;

        return Math.round(comfortIndex * 10.0) / 10.0;
    }

    //геттеры сеттеры
    public boolean getHasLiftFunction() {
        return hasLiftFunction;
    }

    public void setHasLiftFunction(boolean hasLiftFunction) {
        this.hasLiftFunction = hasLiftFunction;
    }

    public boolean getHasGlass() {
        return hasGlass;
    }

    public void setHasGlass(boolean hasGlass) {
        this.hasGlass = hasGlass;
    }

    public int getMaxTiltAngle() {
        return maxTiltAngle;
    }

    public void setMaxTiltAngle(int maxTiltAngle) {
        if (maxTiltAngle >= 15) {
            this.maxTiltAngle = maxTiltAngle;
        } else {
            System.out.println("Max tilt angle must be > 15 degrees!");
        }
        
    }
     

    //собственные методы класса
    public void adjustTiltAngle(int angle) {
        if (angle <= 0) {
            System.out.println("Modern chair: back is vertical now.");
        } else if (angle <= this.maxTiltAngle) {
            System.out.println("Modern chair: back angle adjusted to " + angle + " degrees.");
        } else {
            System.out.println("Modern chair: angle limit is " + this.maxTiltAngle + " degrees.");
        }
    }

    public void toggleLift() {
        if (this.hasLiftFunction) {
            System.out.println("Modern chair: chair height adjusted by gas lift.");
        } else {
            System.out.println("Modern chair: height adjustment is not available for this chair.");
        }
    }
}
