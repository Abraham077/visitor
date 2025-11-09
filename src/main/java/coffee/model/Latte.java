package coffee.model;

import coffee.visitor.CoffeeVisitor;


public class Latte implements Coffee {
    private static final double BASE_PRICE = 3.5;
    private final boolean withSyrup;

    public Latte(boolean withSyrup) {
        this.withSyrup = withSyrup;
    }

    public double getBasePrice() {
        return BASE_PRICE;
    }

    public boolean hasSyrup() {
        return withSyrup;
    }

    @Override
    public void accept(CoffeeVisitor visitor) {
        visitor.visit(this);
    }
}
