package products;

public abstract class Chair {
    private String sitAndBackColor;
    private String legsColor;
    private boolean isSoftSit;
    private boolean isSoftBack;
    private boolean isOccupied;

    public Chair(String sitAndBackColor, String legsColor, boolean isSoftSit, boolean isSoftBack) {
        this.sitAndBackColor = sitAndBackColor;
        this.legsColor = legsColor;
        this.isSoftSit = isSoftSit;
        this.isSoftBack = isSoftBack;
    }

    public abstract String getStyleName();
    public abstract double calculateComfortIndex(); //реализую в каждом калссе по своеум

    //релизация одинакова для кажлого типа стула
    public void sitOn() {
        if (isOccupied) {
            System.out.println("Chair is occupied!");
        } else {
            System.out.println("You sat on " + getStyleName() + " chair.");
            isOccupied = true;
        }
    }

    public  void sitOff() {
        if (isOccupied) {
            System.out.println("You sit off from " + getStyleName() + " chair! Now it's free!");
            isOccupied = false;
        } else {
            System.out.println("The chair is already empty!");
        }
    }



    //геттеры и сеттеры
    public String getSitAndBackColor() {
        return sitAndBackColor;
    }

    public void setSitAndBackColor(String sitAndBackColor) {
        this.sitAndBackColor = sitAndBackColor;
    }

    public String getLegsColor() {
        return legsColor;
    }

    public void setLegsColor(String legsColor) {
        this.legsColor = legsColor;
    }

    public boolean isSoftSit() {
        return isSoftSit;
    }

    public void setSoftSit(boolean softSit) {
        this.isSoftSit = softSit;
    }

    public boolean isSoftBack() {
        return isSoftBack;
    }

    public void setSoftBack(boolean softBack) {
        this.isSoftBack = softBack;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        this.isOccupied = occupied;
    }
}
