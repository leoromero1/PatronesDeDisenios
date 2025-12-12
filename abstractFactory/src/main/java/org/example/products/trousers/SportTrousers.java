package org.example.products.trousers;

import org.example.products.ITrousers;

public class SportTrousers implements ITrousers {
    @Override
    public boolean hasPockets() {
        System.out.println("Pantalones deportivos -- tiene bolsillos? -> NO");
        return false;
    }

    @Override
    public boolean getClosureType() {
        System.out.println("Pantalones deportivos -- tipo de cierre? -> SIN CIERRE");
        return false;
    }
}
