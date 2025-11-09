package coffee.model;

import coffee.visitor.CoffeeVisitor;

public class Espresso implements Coffee {
    private static final double BASE_PRICE = 2.5;

    public double getBasePrice() {
        return BASE_PRICE;
    }

    @Override
    public void accept(CoffeeVisitor visitor) {
        visitor.visit(this);
    }
}
