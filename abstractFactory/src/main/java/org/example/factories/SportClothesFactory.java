package org.example.factories;

import org.example.IClothesFactory;
import org.example.products.IShirt;
import org.example.products.IShoe;
import org.example.products.ITrousers;
import org.example.products.shirt.SportShirt;
import org.example.products.shoe.SportShoe;
import org.example.products.trousers.SportTrousers;

public class SportClothesFactory implements IClothesFactory {
    @Override
    public IShoe createShoes() {
        return new SportShoe();
    }

    @Override
    public IShirt createShirt() {
        return new SportShirt();
    }

    @Override
    public ITrousers createTrousers() {
        return new SportTrousers();
    }
}
