package factories;

import modern.ModernChair;
import modern.ModernSofa;
import modern.ModernTable;
import products.Chair;
import products.Sofa;
import products.Table;

public class ModernFactory implements MainFurnitureFactory {

    @Override
    public Chair createChair(ChairParams params) {
        return new ModernChair(params.sitAndBackColor, params.legsColor, params.isSoftSit, params.isSoftBack,
                               params.hasGlass, params.hasLiftFunction, params.maxTiltAngle);
    }

    @Override
    public Table createTable(TableParams params) {
        return new ModernTable(params.seatsCount, params.maxLoad, params.isOccupied, params.length, params.width,
                               params.hasExtendableFunction, params.hasGlassTop, params.hasCableChannel);
    }

    @Override
    public Sofa createSofa(SofaParams params) {
        return new ModernSofa(params.seatsCount, params.hasExtendableFunction,
                              params.hasUsbChargers, params.hasAdjustableHeadrests, params.hasLedLightning);
    }
}