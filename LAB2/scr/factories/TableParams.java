package factories;

public class TableParams {
    //общие
    public int seatsCount = 4;
    public int maxLoad = 100;
    public boolean isOccupied = false;
    public double length = 1.5;
    public double width = 1.0;

    // лофт
    public String topWoodType = "oak";
    public int topThickness = 35;
    public boolean hasSteelInTop = true;

    // модерн
    public boolean hasExtendableFunction = false;
    public boolean hasGlassTop = false;
    public boolean hasCableChannel = true;

    // викторианский
    public int age = 75;
    public boolean hasCarvedLegs = true;
    public String woodType = "mahogany";
}
