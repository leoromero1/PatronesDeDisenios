package org.example.products.shoe;

import org.example.products.IShoe;

public class GalaShoe implements IShoe {
    @Override
    public boolean isElegantShoes() {
        System.out.println("Zapatos de gala-- son zapatos elegentes? -> SI");
        return true;
    }

    @Override
    public boolean isRunningShoes() {
        System.out.println("Zapatos de gala-- son zapatos para correr? -> NO");
        return false;
    }
}
