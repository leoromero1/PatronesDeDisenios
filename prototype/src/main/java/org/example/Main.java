package org.example;

import org.example.prototype.PriceList;
import org.example.prototype.Product;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        //lista de precios inicial
        PriceList priceList = new PriceList("Lista Normal");

        List<Product> productList = List.of(
                new Product("Computadora", 200000),
                new Product("Mause", 4000),
                new Product("Teclado", 9000),
                new Product("Monitor", 180000),
                new Product("Auriculares", 10000));
        priceList.setProductList(productList);
        System.out.println(priceList);

        PriceList priceList2 = (PriceList) priceList.clone();

        //lista de precios modificada
        priceList2.setName("Lista Prefer");

        for (Product product : priceList2.getProductList()) {
            product.setPrice(product.getPrice() * 0.9);
        }

        System.out.println(priceList2);
    }
}
