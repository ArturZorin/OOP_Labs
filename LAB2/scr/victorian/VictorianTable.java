package victorian;

import products.Table;

public class VictorianTable extends Table {
    private int age;
    private boolean hasCarvedLegs;
    private String woodType;


    public VictorianTable(int seatsCount, int maxLoad, boolean isOccupied, double length, double width,
                       int age, boolean hasCarvedLegs, String woodType) {
        super(seatsCount, maxLoad, isOccupied, length, width);
        this.age = age;
        this.hasCarvedLegs = hasCarvedLegs;
        this.woodType = woodType;
    }

    //геттеры и сеттеры
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 1) {
            this.age = age;
        } else {
            System.out.println("Age must be > 1 year!");
        }
    }
    public boolean getHasCarvedLegs() {
        return hasCarvedLegs;
    }

    public void setHasCarvedLegs(boolean hasCarvedLegs) {
        this.hasCarvedLegs = hasCarvedLegs;
    }

    public String getWoodType() {
        return woodType;
    }

    public void setWoodType(String woodType) {
        this.woodType = woodType;
    }


    //реализация методов абстрактного класса
    @Override
    public String getStyleName() {
        return "victorian";
    }

    @Override
    public double calculateDurabilityIndex() {
        double durabilityIndex = 1.0;

        if (this.woodType.equals("mahogany")) {
            durabilityIndex *= 1.7;
        } else if (this.woodType.equals("oak")) {
            durabilityIndex *= 1.5;
        } else if (this.woodType.equals("walnut")) {
            durabilityIndex *= 1.2;
        } else {
            durabilityIndex *= 1.0;
        }

        if (this.age > 100) {
            durabilityIndex *= 0.8;
        }

        if (this.hasCarvedLegs) {
            durabilityIndex -= 0.1;
        }

        return Math.round(durabilityIndex * 100.0) / 100.0;
    }

    //реализация собственных методов класас
    public double appraiseAntiqueValue() {
        double price = 500;

        if (this.woodType.equals("mahogany")) {
            price *= 2.5;
        } else if (this.woodType.equals("walnut")) {
            price *= 2.0;
        } else if (this.woodType.equals("oak")) {
            price *= 1.5;
        } else {
            price *= 1.0;
        }

        price *= age / 10.0;
        
        return Math.round(price * 100.0) / 100.0;
    }

    public void polishTable() {
        System.out.println("The victorian table polished now!");
    }

}
