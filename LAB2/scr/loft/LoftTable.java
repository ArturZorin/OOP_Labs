package loft;

import products.Table;

public class LoftTable extends Table {
    private String topWoodType;
    private int topThickness;
    private boolean hasSteelInTop;

    public LoftTable(int seatsCount, int maxLoad, boolean isOccupied, double length, double width,
                       String topWoodType, int topThickness, boolean hasSteelInTop) {
        super(seatsCount, maxLoad, isOccupied, length, width);
        this.topWoodType = topWoodType;
        this.topThickness = topThickness;
        this.hasSteelInTop = hasSteelInTop;
    }

    //реализация методов абстрактного класса
    @Override
    public String getStyleName() {
        return "loft";
    }

    @Override
    public double calculateDurabilityIndex() {
        double durabilityIndex = 1.0;
        
        if (this.hasSteelInTop) {
            durabilityIndex = 1.5;
        }

        if (this.topThickness > 7) {
            durabilityIndex += 1;
        } else if (this.topThickness > 4) {
            durabilityIndex += 0.5;
        }

        if (this.topWoodType.equals("oak")) {
            durabilityIndex += 1.0; //прочная
        } else if (this.topWoodType.equals("larch")) {
            durabilityIndex += 0.5; //средний
        } else if (this.topWoodType.equals("pine")) {
            durabilityIndex += 0.2; //непрочная
        }

        return Math.round(durabilityIndex * 10.0) / 10.0;
    }


    //геттеры сеттеры
    public String getTopWoodType() {
        return topWoodType;
    }

    public void setTopWoodType(String topWoodType) {
        this.topWoodType = topWoodType;
    }

    public boolean getHasSteelInTop() {
        return hasSteelInTop;
    }

    public void setHasSteelInTop(boolean hasSteelInTop) {
        this.hasSteelInTop = hasSteelInTop;
    }

    public int getTopThickness() {
        return topThickness;
    }

    public void setTopThickness(int topThickness) {
        if (topThickness >= 10) {
            this.topThickness = topThickness;
        } else {
            System.out.println("Top thicknesse must be >= 10 mm!");
        }
        
    }


    //собственные методы классаъ
    //шлифовка столешницы
    public void sandAndRefinishTop() {
        if (this.topThickness >= 15) {
            this.topThickness = this.topThickness - 2;
            System.out.println("Loft " + this.topWoodType + " table - tabletop sanded and oiled. Current thickness: " + this.topThickness + " mm.");
        } else {
            System.out.println("Sorry, tabletop is too thin (" + this.topThickness + " mm).");
        }
    }

    //расчет веса столешницы
    public double estimatedTopWeight() {
        double vInM3 = getLength() * getWidth() * (this.topThickness / 1000.0);
        double weight;

        if (this.topWoodType.equals("oak")) {
            weight = vInM3 * 750;
        } else if (this.topWoodType.equals("larch")) {
            weight = vInM3 * 700;
        } else if (this.topWoodType.equals("pine")) {
            weight = vInM3 * 500;
        } else {
            weight = vInM3 * 650;
        }

        if (this.hasSteelInTop) {
            weight += 10.0;
        }

        return Math.round(weight * 10.0) / 10.0;
    }
}
