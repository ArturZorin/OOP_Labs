package loft;

import products.Sofa;

public class LoftSofa extends Sofa {
    private String metalColor;
    private boolean hasWoodPalletBase;

    public LoftSofa(int seatsCount, boolean hasExtendableFunction,
                    boolean hasWoodPalletBase, String metalColor) {
        super(seatsCount, hasExtendableFunction);
        this.metalColor = metalColor;
        this.hasWoodPalletBase = hasWoodPalletBase;
    }


    //реаулизцаия методов абстрактного класса
    @Override
    public String getStyleName() {
        return "loft";
    }

    @Override
    public double calculateRelaxIndex() {
        double relaxIndex = 5.0;
        
        if (this.hasWoodPalletBase) {
            relaxIndex -= 0.5;
        }

        return Math.round(relaxIndex * 10.0) / 10.0;
    }

    //геттеры и сеттеры
    public String getMetalColor() {
        return metalColor;
    }

    public void setMetalColor(String metalColor) {
        this.metalColor = metalColor;
    }

    public boolean getHasWoodPalletBase() {
        return hasWoodPalletBase;
    }

    public void setHasWoodPalletBase(boolean hasWoodPalletBase) {
        this.hasWoodPalletBase = hasWoodPalletBase;
    }

    //собственные методы класса
    public void treatWoodPallets() {
        if (this.hasWoodPalletBase) {
            System.out.println("Wooden pallet base treated with oil.");
        } else {
            System.out.println("Sorry, this model haven't a wooden pallet base.");
        }
    }

    public void inspectMetalFrame() {
        System.out.println("The " + this.metalColor + " metal frame of " + getStyleName() + " sofa inspected, no defects found.");
    }
}
