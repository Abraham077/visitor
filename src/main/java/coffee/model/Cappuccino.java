package coffee.model;

import coffee.visitor.CoffeeVisitor;


public class Cappuccino implements Coffee {
    private static final double BASE_PRICE = 3.0;
    private final double milkFoamLevel; // from 0.0 to 1.0

    public Cappuccino(double milkFoamLevel) {
        if (milkFoamLevel < 0 || milkFoamLevel > 1) {
            throw new IllegalArgumentException("Milk foam level must be between 0 and 1");
        }
        this.milkFoamLevel = milkFoamLevel;
    }

    public double getBasePrice() {
        return BASE_PRICE;
    }

    public double getMilkFoamLevel() {
        return milkFoamLevel;
    }

    @Override
    public void accept(CoffeeVisitor visitor) {
        visitor.visit(this);
    }
}
