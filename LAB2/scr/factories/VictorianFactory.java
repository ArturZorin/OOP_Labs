package factories;

import products.Chair;
import products.Sofa;
import products.Table;
import victorian.VictorianChair;
import victorian.VictorianSofa;
import victorian.VictorianTable;

public class VictorianFactory implements MainFurnitureFactory {
    @Override
    public Chair createChair(ChairParams params) {
        return new VictorianChair(params.sitAndBackColor, params.legsColor, params.isSoftSit, params.isSoftBack,
                                  params.material, params.ornamentStyle, params.softFilling);
    }

    @Override
    public Table createTable(TableParams params) {
        return new VictorianTable(params.seatsCount, params.maxLoad, params.isOccupied, params.length, params.width,
                                  params.age, params.hasCarvedLegs, params.woodType);
    }

    @Override
    public Sofa createSofa(SofaParams params) {
        return new VictorianSofa(params.seatsCount, params.hasExtendableFunction,
                                 params.textileType, params.pillowsCount, params.age);
    }
}