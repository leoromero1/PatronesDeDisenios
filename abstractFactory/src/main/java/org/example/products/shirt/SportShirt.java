package org.example.products.shirt;

import org.example.products.IShirt;

public class SportShirt implements IShirt {

    @Override
    public boolean hasLongSleeves() {
        System.out.println("Camisa deportiva-- tiene mangas largas? -> NO");
        return false;
    }

    @Override
    public boolean hasButtons() {
        System.out.println("Camisa deportiva-- tiene botones? -> NO");
        return false;
    }
}
