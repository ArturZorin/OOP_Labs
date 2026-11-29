package modern;

import products.Sofa;

public class ModernSofa extends Sofa {
    private boolean hasUsbChargers;
    private boolean hasAdjustableHeadrests;
    private boolean hasLedLightning;
    private boolean isTurnedOnLedLightning;

    public ModernSofa (int seatsCount, boolean hasExtendableFunction,
                      boolean hasUsbChargers, boolean hasAdjustableHeadrests, boolean hasLedLightning) {
        super(seatsCount, hasExtendableFunction);
        this.hasUsbChargers = hasUsbChargers;
        this.hasAdjustableHeadrests = hasAdjustableHeadrests;
        this.hasLedLightning = hasLedLightning;
        this.isTurnedOnLedLightning = false;
    }

    //методы абстрактного класса
    @Override
    public String getStyleName() {
        return "modern";
    }

    @Override
    public double calculateRelaxIndex() {
        double relaxIndex = 5.0;

        if (this.getHasExtendeableFunction()) {
            relaxIndex += 1.5;
        }
        if (this.hasAdjustableHeadrests) {
            relaxIndex += 1.5;
        }
        if (this.hasUsbChargers) {
            relaxIndex += 0.5;
        }

        return Math.round(relaxIndex * 10.0) / 10.0;
    }


    
    // геттеры и сеттыры
    public boolean getHasUsbCharger() {
        return hasUsbChargers;
    }

    public void setHasUsbCharger(boolean hasUsbChargers) {
        this.hasUsbChargers = hasUsbChargers;
    }

    public boolean getHasAdjustableHeadrests() {
        return hasAdjustableHeadrests;
    }

    public void setHasAdjustableHeadrests(boolean hasAdjustableHeadrests) {
        this.hasAdjustableHeadrests = hasAdjustableHeadrests;
    }

    public boolean getHasLedLightning() {
        return hasLedLightning;
    }

    public void setHasLedLightning(boolean hasLedLightning) {
        this.hasLedLightning = hasLedLightning;

        if (!hasLedLightning) {
            this.isTurnedOnLedLightning = false;
        }
    }

    public boolean getIsTurnedOnLedLightning() {
        return isTurnedOnLedLightning;
    }

    public void setIsTurnedOnLedLightning(boolean isTurnedOnLedLightning) {
        if (this.hasLedLightning) {
            this.isTurnedOnLedLightning = isTurnedOnLedLightning;
        } else {
            System.out.println("Sorry, this modern sofa haven't LED lighting!");
        }
    }



    //собств методы
    public void chargeDevice() {
        if (this.hasUsbChargers) {
            System.out.println("Device is charging by USB port on the " + getStyleName() + " sofa.");
        } else {
            System.out.println("Sorry, this modern sofa hasn't USB charger!");
        }
    }

    public void enableLedLighting() {
        if (this.hasLedLightning) {
            if (this.isTurnedOnLedLightning) {
                System.out.println("LED lightning on the " + getStyleName() + " sofa is already turned on.");
            } else {
                this.isTurnedOnLedLightning = true;
                System.out.println("LED lightning on the " + getStyleName() + " sofa is turned ON.");
            }
        } else {
            System.out.println("Sorry, this modern sofa haven't LED lighting!");
        }
    }

    public void disableLedLighting() {
        if (this.hasLedLightning) {
            if (this.isTurnedOnLedLightning) {
                System.out.println("LED lightning on the " + getStyleName() + " sofa is turned OFF.");
                this.isTurnedOnLedLightning = false;
            } else {
                System.out.println("LED lightning on the " + getStyleName() + " sofa is already turned OFF.");
            }
        } else {
            System.out.println("Sorry, this modern sofa does not have LED lighting!");
        }
    }
}
