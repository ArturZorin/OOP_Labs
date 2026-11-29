package factories;

import products.Chair;
import products.Sofa;
import products.Table;

public interface MainFurnitureFactory {
    Chair createChair(ChairParams params);
    Table createTable(TableParams params);
    Sofa createSofa(SofaParams params);
}
