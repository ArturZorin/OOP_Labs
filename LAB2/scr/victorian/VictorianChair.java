package victorian;

import products.Chair;

public class VictorianChair extends Chair{
    private String material;
    private String ornamentStyle;
    private String softFilling;
    
    public VictorianChair(String sitAndBackColor, String legsColor, boolean isSoftSit, boolean isSoftBack,
                       String material, String ornamentStyle, String softFilling) {
        super(sitAndBackColor, legsColor, isSoftSit, isSoftBack);
        this.material = material;
        this.ornamentStyle = ornamentStyle;
        this.softFilling = softFilling;
    }

    //геттеры сеттерф
    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getOrnamentStyle() {
        return ornamentStyle;
    }

    public void setOrnamentStylee(String ornamentStyle) {
        this.ornamentStyle = ornamentStyle;
    }

    public String getSoftFilling() {
        return softFilling;
    }

    public void setSoftFilling(String softFilling) {
        this.softFilling = softFilling;
    }

    //реализация методов абстрактного класса
    @Override 
    public String getStyleName() {
        return "victoian";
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

        if (this.material.equals("wood")) {
            comfortIndex *= 1.2;
        } else {
            comfortIndex *= 1.0;
        }

        if (this.softFilling.equals("latex")) {
            comfortIndex *= 1.2; //дорогой
        } else if (this.softFilling.equals("independent springs")) {
            comfortIndex *= 1.0; //средний
        } else if (this.softFilling.equals("syntephon")) {
            comfortIndex *= 0.8; //дешево
        } else {
            comfortIndex *= 1.0;
        }

        return Math.round(comfortIndex * 10.0) / 10.0;
    }
}
