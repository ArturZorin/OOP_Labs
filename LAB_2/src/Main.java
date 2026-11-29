import factories.*;
import loft.LoftSofa;
import loft.LoftTable;
import modern.ModernChair;
import modern.ModernSofa;
import modern.ModernTable;
import products.Chair;
import products.Sofa;
import products.Table;
import victorian.VictorianSofa;
import victorian.VictorianTable;

public class Main {
    public static void main(String[] args) {


        System.out.println("1. LOFT STYLE");
        MainFurnitureFactory loftFactory = new LoftFactory();

        
        ChairParams loftChairParams = new ChairParams();
        loftChairParams.sitAndBackColor = "brown";
        loftChairParams.legsColor = "black";
        loftChairParams.isSoftSit = true;
        loftChairParams.isSoftBack = false;
        loftChairParams.woodType = "oak";
        loftChairParams.metalProfileType = "square tube";
        loftChairParams.hasVisibleWelds = true;

        Chair loftChair = loftFactory.createChair(loftChairParams);
        System.out.println("\nLoft Chair");
        System.out.println("Style: " + loftChair.getStyleName());
        System.out.println("Comfort index: " + loftChair.calculateComfortIndex());
        loftChair.sitOn();
        loftChair.sitOff();

        TableParams loftTableParams = new TableParams();
        loftTableParams.seatsCount = 6;
        loftTableParams.maxLoad = 200;
        loftTableParams.length = 2.0;
        loftTableParams.width = 1.0;
        loftTableParams.topWoodType = "oak";
        loftTableParams.topThickness = 40;
        loftTableParams.hasSteelInTop = true;

        Table loftTable = loftFactory.createTable(loftTableParams);
        System.out.println("\nLoft Table");
        System.out.println("Style: " + loftTable.getStyleName());
        System.out.println("Durability index: " + loftTable.calculateDurabilityIndex());
        System.out.println("Area: " + loftTable.calculateArea());
        loftTable.occupyTable();
        loftTable.freeTable();
        if (loftTable instanceof LoftTable lt) {
            System.out.println("Estimated top weight: " + lt.estimatedTopWeight() + " kg");
            lt.sandAndRefinishTop();
        }

        SofaParams loftSofaParams = new SofaParams();
        loftSofaParams.seatsCount = 4;
        loftSofaParams.hasExtendableFunction = true;
        loftSofaParams.hasWoodPalletBase = true;
        loftSofaParams.metalColor = "graphite";

        Sofa loftSofa = loftFactory.createSofa(loftSofaParams);
        System.out.println("\nLoft Sofa");
        System.out.println("Style: " + loftSofa.getStyleName());
        System.out.println("Relax index: " + loftSofa.calculateRelaxIndex());
        loftSofa.sitOn();
        loftSofa.lieOn();
        System.out.println("Occupied seats: " + loftSofa.getOccupiedSeatsCount());
        loftSofa.sitOff();
        loftSofa.lieOff();
        loftSofa.extendSofa();
        System.out.println("Seats after extend: " + loftSofa.getSeatsCount());
        if (loftSofa instanceof LoftSofa ls) {
            ls.treatWoodPallets();
            ls.inspectMetalFrame();
        }

        System.out.println("\n2. MODERN STYLE");
        MainFurnitureFactory modernFactory = new ModernFactory();

        ChairParams modernChairParams = new ChairParams();
        modernChairParams.sitAndBackColor = "white";
        modernChairParams.isSoftSit = true;
        modernChairParams.isSoftBack = true;
        modernChairParams.hasGlass = false;
        modernChairParams.hasLiftFunction = true;
        modernChairParams.maxTiltAngle = 45;

        Chair modernChair = modernFactory.createChair(modernChairParams);
        System.out.println("\nModern Chair");
        System.out.println("Style: " + modernChair.getStyleName());
        System.out.println("Comfort index: " + modernChair.calculateComfortIndex());
        modernChair.sitOn();
        modernChair.sitOff();
        if (modernChair instanceof ModernChair mc) {
            mc.adjustTiltAngle(30);
            mc.adjustTiltAngle(60);
            mc.toggleLift();
        }

        TableParams modernTableParams = new TableParams();
        modernTableParams.seatsCount = 4;
        modernTableParams.length = 1.8;
        modernTableParams.width = 0.9;
        modernTableParams.hasExtendableFunction = true;
        modernTableParams.hasGlassTop = true;
        modernTableParams.hasCableChannel = true;

        Table modernTable = modernFactory.createTable(modernTableParams);
        System.out.println("\nModern Table");
        System.out.println("Style: " + modernTable.getStyleName());
        System.out.println("Durability index: " + modernTable.calculateDurabilityIndex());
        System.out.println("Area: " + modernTable.calculateArea());
        modernTable.occupyTable();
        modernTable.freeTable();
        if (modernTable instanceof ModernTable mt) {
            mt.extendTable();
            mt.routeCables();
        }

        SofaParams modernSofaParams = new SofaParams();
        modernSofaParams.seatsCount = 3;
        modernSofaParams.hasExtendableFunction = true;
        modernSofaParams.hasUsbChargers = true;
        modernSofaParams.hasAdjustableHeadrests = true;
        modernSofaParams.hasLedLightning = true;

        Sofa modernSofa = modernFactory.createSofa(modernSofaParams);
        System.out.println("\nModern Sofa");
        System.out.println("Style: " + modernSofa.getStyleName());
        System.out.println("Relax index: " + modernSofa.calculateRelaxIndex());
        modernSofa.lieOn();
        modernSofa.lieOff();
        if (modernSofa instanceof ModernSofa ms) {
            ms.chargeDevice();
            ms.enableLedLighting();
            ms.enableLedLighting(); 
            ms.disableLedLighting();
        }


        System.out.println("\n3. VICTORIAN STYLE");
        MainFurnitureFactory victorianFactory = new VictorianFactory();

        ChairParams victorianChairParams = new ChairParams();
        victorianChairParams.sitAndBackColor = "burgundy";
        victorianChairParams.legsColor = "dark oak";
        victorianChairParams.isSoftSit = true;
        victorianChairParams.isSoftBack = true;
        victorianChairParams.material = "wood";
        victorianChairParams.ornamentStyle = "baroque";
        victorianChairParams.softFilling = "latex";

        Chair victorianChair = victorianFactory.createChair(victorianChairParams);
        System.out.println("\nVictorian Chair");
        System.out.println("Style: " + victorianChair.getStyleName());
        System.out.println("Comfort index: " + victorianChair.calculateComfortIndex());
        victorianChair.sitOn();
        victorianChair.sitOff();

        TableParams victorianTableParams = new TableParams();
        victorianTableParams.seatsCount = 8;
        victorianTableParams.length = 2.8;
        victorianTableParams.width = 1.2;
        victorianTableParams.age = 120;
        victorianTableParams.hasCarvedLegs = true;
        victorianTableParams.woodType = "mahogany";

        Table victorianTable = victorianFactory.createTable(victorianTableParams);
        System.out.println("\nVictorian Table");
        System.out.println("Style: " + victorianTable.getStyleName());
        System.out.println("Durability index: " + victorianTable.calculateDurabilityIndex());
        System.out.println("Area: " + victorianTable.calculateArea());
        victorianTable.occupyTable();
        victorianTable.freeTable();
        if (victorianTable instanceof VictorianTable vt) {
            System.out.println("Appraised antique value: $" + vt.appraiseAntiqueValue());
            vt.polishTable();
        }

        SofaParams victorianSofaParams = new SofaParams();
        victorianSofaParams.seatsCount = 3;
        victorianSofaParams.hasExtendableFunction = false;
        victorianSofaParams.textileType = "silk";
        victorianSofaParams.pillowsCount = 5;
        victorianSofaParams.age = 85;

        Sofa victorianSofa = victorianFactory.createSofa(victorianSofaParams);
        System.out.println("\nVictorian Sofa");
        System.out.println("Style: " + victorianSofa.getStyleName());
        System.out.println("Relax index: " + victorianSofa.calculateRelaxIndex());
        victorianSofa.sitOn();
        victorianSofa.sitOff();
        if (victorianSofa instanceof VictorianSofa vs) {
            vs.fluffPillows();
            vs.checkAntiqueStatus();
        }
    }
}
