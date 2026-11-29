package victorian;

import products.Sofa;

public class VictorianSofa extends Sofa {
    private String textileType;
    private int pillowsCount;
    private int age;

    public VictorianSofa(int seatsCount, boolean hasExtendableFunction,
                         String textileType, int pillowsCount, int age) {
        super(seatsCount, hasExtendableFunction);
        this.textileType = textileType;
        this.pillowsCount = pillowsCount;
        this.age = age;
    }

    //методы абстрактного класса
    @Override
    public String getStyleName() {
        return "victorian";
    }

    @Override
    public double calculateRelaxIndex() {
        double relaxIndex = 6.0;

       if (this.textileType.equals("silk")) {
            relaxIndex *= 1.3; // дорого
        } else if (this.textileType.equals("velvet")) {
            relaxIndex *= 1.2; // середина
        } else if (this.textileType.equals("cotton")) {
            relaxIndex *= 0.8; // дешево
        } else {
            relaxIndex *= 1.0;
        }

        relaxIndex += this.pillowsCount * 0.3;

        return Math.round(relaxIndex * 10.0) / 10.0;
    }


    //геттер и стеттеры
    public String getTextileType() {
        return textileType;
    }

    public void setTextileType(String textileType) {
        this.textileType = textileType;
    }

    public int getPillowsCount() {
        return pillowsCount;
    }

    public void setPillowsCount(int pillowsCount) {
        if (pillowsCount >= 0) {
            this.pillowsCount = pillowsCount;
        } else {
            System.out.println("Pillows count must be >= 0!");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age must be >= 0!");
        }
    }
    

    //собств методы класса
    public void fluffPillows() {
        if (this.pillowsCount > 0) {
            System.out.println("The " + this.pillowsCount + " pillows on the " + getStyleName() + " sofa fluffed.");
        } else {
            System.out.println("There are no pillows on this " + getStyleName() + " sofa.");
        }
    }

    public void checkAntiqueStatus() {
        if (this.age >= 50) {
            System.out.println("This sofa (" + getStyleName() + ") is antique (age - " + getAge() + ").");
        } else {
            System.out.println("This sofa (" + getStyleName() + ") is NOT antique (age - " + getAge() + ").");
        }
    }
}
