package loft;

import products.Chair;

public class LoftChair extends Chair{
    private String woodType;
    private String metalProfileType;
    private boolean hasVisibleWelds;

    public LoftChair(String sitAndBackColor, String legsColor, boolean isSoftSit, boolean isSoftBack,
                       String woodType, String metalProfileType, boolean hasVisibleWelds) {
        super(sitAndBackColor, legsColor, isSoftSit, isSoftBack);
        this.woodType = woodType;
        this.metalProfileType = metalProfileType;
        this.hasVisibleWelds = hasVisibleWelds;
    }

    //геттеры сеттерф
    public String getWoodType() {
        return woodType;
    }

    public void setWoodType(String woodType) {
        this.woodType = woodType;
    }

    public String getMetalProfileType() {
        return metalProfileType;
    }

    public void setMetalProfileType(String metalProfileType) {
        this.metalProfileType = metalProfileType;
    }

    public boolean getHasVisibleWelds() {
        return hasVisibleWelds;
    }

    public void setHasVisibleWelds(boolean hasVisibleWelds) {
        this.hasVisibleWelds = hasVisibleWelds;
    }

    //реализация методов абстрактного класса
    @Override 
    public String getStyleName() {
        return "loft";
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

        if (this.hasVisibleWelds) {
            comfortIndex *= 0.8;
        } else {
            comfortIndex *= 1.2;
        }

        if (this.woodType.equals("oak")) {
            comfortIndex *= 1.2; //дорогой
        } else if (this.woodType.equals("larch")) {
            comfortIndex *= 1.0; //средний
        } else if (this.woodType.equals("pine")) {
            comfortIndex *= 0.8; //дешево
        } else {
            comfortIndex *= 1.0;
        }

        return Math.round(comfortIndex * 10.0) / 10.0;
    }
}
