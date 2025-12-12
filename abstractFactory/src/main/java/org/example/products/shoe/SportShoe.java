package org.example.products.shoe;

import org.example.products.IShoe;

public class SportShoe implements IShoe {

    @Override
    public boolean isElegantShoes() {
        System.out.println("zapatos deportivos--son zapatos elegentes? -> NO");
        return false;
    }

    @Override
    public boolean isRunningShoes() {
        System.out.println("zapatos deportivos-- Son zapatos para correr? -> si");
        return true;
    }
}
