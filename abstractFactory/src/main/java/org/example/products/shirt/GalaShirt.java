package org.example.products.shirt;

import org.example.products.IShirt;

public class GalaShirt implements IShirt {
    @Override
    public boolean hasLongSleeves() {
        System.out.println("Camisa de Gala -- tiene mangas largas -> SI");
        return false;
    }

    @Override
    public boolean hasButtons() {
        System.out.println("Camisa de gala-- tiene botones -> SI");
        return true;
    }
}
