package org.example.factories;

import org.example.IClothesFactory;
import org.example.products.IShirt;
import org.example.products.IShoe;
import org.example.products.ITrousers;
import org.example.products.shirt.GalaShirt;
import org.example.products.shoe.GalaShoe;
import org.example.products.trousers.GalaTrousers;

public class GalaClothesFactory implements IClothesFactory {
    @Override
    public IShoe createShoes() {
        return new GalaShoe();
    }

    @Override
    public IShirt createShirt() {
        return new GalaShirt();
    }

    @Override
    public ITrousers createTrousers() {
        return new GalaTrousers();
    }
}
