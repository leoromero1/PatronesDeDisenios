package org.example;

import org.example.products.IShirt;
import org.example.products.IShoe;
import org.example.products.ITrousers;

public interface IClothesFactory {
    IShoe createShoes();
    IShirt createShirt();
    ITrousers createTrousers();
}
