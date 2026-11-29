package factories;

public class ChairParams {
    //общие парметры
    public String sitAndBackColor = "black";
    public String legsColor = "black";
    public boolean isSoftSit = true;
    public boolean isSoftBack = true;

    // викторианский стул
    public String material = "mahogany";
    public String ornamentStyle = "floral";
    public String softFilling = "independent springs";

    // модерн стул
    public boolean hasGlass = false;
    public boolean hasLiftFunction = true;
    public int maxTiltAngle = 30;

    // лофт стул
    public String woodType = "oak";
    public String metalProfileType = "square tube";
    public boolean hasVisibleWelds = true;
}
