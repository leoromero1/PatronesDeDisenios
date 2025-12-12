package org.example.products.trousers;

import org.example.products.ITrousers;

public class GalaTrousers implements ITrousers {
    @Override
    public boolean hasPockets() {
        System.out.println("Pantalones de Gala -- tiene bolsillos? -> SI");
        return true;
    }

    @Override
    public boolean getClosureType() {
        System.out.println("Pantalones De Gala -- tipo de cierre? -> CON CIERRE");
        return false;
    }
}
