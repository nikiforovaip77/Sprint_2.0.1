package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food implements Discountable {
    private String colour;

    public Apple(int amount, double price, String colour) {
        super(amount, price, true); // яблоки — вегетарианский продукт
        this.colour = colour;
    }

    public String getColour() {
        return colour;
    }

    @Override
    public double getDiscount() {
        return colour.equals(Colour.RED)
                ? Discount.RED_APPLE_DISCOUNT  // скидка для красных яблок (60 процентов)
                : Discount.NO_DISCOUNT;       // иначе 0 процентов
    }
}