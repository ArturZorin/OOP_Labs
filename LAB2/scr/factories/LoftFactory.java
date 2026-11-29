package factories;

import loft.LoftChair;
import loft.LoftSofa;
import loft.LoftTable;
import products.Chair;
import products.Sofa;
import products.Table;

public class LoftFactory implements MainFurnitureFactory {
    @Override
    public Chair createChair(ChairParams params) {
        return new LoftChair(params.sitAndBackColor, params.legsColor, params.isSoftSit, params.isSoftBack,
                             params.woodType, params.metalProfileType, params.hasVisibleWelds);
    }

    @Override
    public Table createTable(TableParams params) {
        return new LoftTable(params.seatsCount, params.maxLoad, params.isOccupied, params.length, params.width,
                             params.topWoodType, params.topThickness, params.hasSteelInTop);
    }

    @Override
    public Sofa createSofa(SofaParams params) {
        return new LoftSofa(params.seatsCount, params.hasExtendableFunction,
                            params.hasWoodPalletBase, params.metalColor);
    }
}