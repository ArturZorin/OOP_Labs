package products;

public abstract class Sofa {
    private int seatsCount;
    private boolean hasExtendeableFunction;
    private int occupiedSeats;
    private int sittingPeopleCount;
    private int lyingPeopleCount;

    public Sofa(int seatsCount, boolean hasExtendeableFunction) {
        this.seatsCount = seatsCount;
        this.hasExtendeableFunction = hasExtendeableFunction;
        this.occupiedSeats = 0;
        this.sittingPeopleCount = 0;
        this.lyingPeopleCount = 0;
    }

    //реализую у каждого класса по своему
    public abstract String getStyleName();
    public abstract double calculateRelaxIndex();

    //обие методы для всех классов
    public void lieOn() {
        int freeSeats = this.seatsCount - this.occupiedSeats;

        if (freeSeats >= 3) {
            System.out.println("You lie on the " + getStyleName() + " sofa.");
            this.lyingPeopleCount += 1;
        } else {
            if (this.hasExtendeableFunction) {
                System.out.println("Sorry, there are not enough seats. You may extend sofa or try to sit on it.");
            } else {
                System.out.println("Sorry, there are not enough seats. You may try to sit on it.");
            }
        }
    }

    public void lieOff() {
        if (this.lyingPeopleCount > 0) {
            System.out.println("You lie off from the " + getStyleName() + " sofa.");
            this.lyingPeopleCount -= 1;
        } else {
            System.out.println("Nobody is lying on the " + getStyleName() + " sofa.");
        }
    }

    public void sitOn() {
        int freeSeats = this.seatsCount - this.occupiedSeats;

        if (freeSeats >= 1) {
            System.out.println("You sit on the " + getStyleName() + " sofa.");
            this.sittingPeopleCount++;
        } else {
            if (this.hasExtendeableFunction) {
                System.out.println("Sorry, there are not enough seats. You may extend sofa.");
            } else {
                System.out.println("Sorry, there are not enough seats.");
            }
        }
    }

    public void sitOff() {
        if (this.sittingPeopleCount > 0) {
            System.out.println("You sit off from the " + getStyleName() + " sofa.");
            this.lyingPeopleCount -= 1;
        } else {
            System.out.println("The " + getStyleName() + " sofa is already empty.");
        }
    }

    public void extendSofa() {
        if (this.hasExtendeableFunction) {
            this.seatsCount += 4;
        } else {
            System.out.println("Sorry< this sofa hasn't extendable function!");
        }
    }


    //геттеры и сеттеры
    public int getSeatsCount() {
        return seatsCount;
    }

    public void setSeatsCount(int seatsCount) {
        if (seatsCount > 0) {
            this.seatsCount = seatsCount;
        } else {
            System.out.println("Seats count mus be > 0!");
        }
        
    }

    public boolean getHasExtendeableFunction() {
        return hasExtendeableFunction;
    }

    public void setHasExtendeableFunction(boolean hasExtendeableFunction) {
        this.hasExtendeableFunction = hasExtendeableFunction;
    }

    public int getOccupiedSeatsCount() {
        return sittingPeopleCount + lyingPeopleCount * 3;
    }

    public void setOccupiedSeatsCount(int occupiedSeatsCount) {
        System.out.println("Sorry, you can not manually set this parametre. Use lieOn(), lieOff(), sitOn(), sitOff() methods.");
    }

    /*public void setOccupiedSeatsCount(int sittingPeopleCount, int lyingPeopleCount) {
        this.occupiedSeats = sittingPeopleCount + lyingPeopleCount * 3;
        this.sittingPeopleCount = sittingPeopleCount;
        this.lyingPeopleCount = lyingPeopleCount;
    }*/
}
