package coffee.visitor;

import coffee.model.*;


public class PriceCalculator implements CoffeeVisitor {

    @Override
    public void visit(Espresso espresso) {
        System.out.printf("Espresso price: $%.2f%n", espresso.getBasePrice());
    }

    @Override
    public void visit(Latte latte) {
        double price = latte.getBasePrice();
        if (latte.hasSyrup()) {
            price += 0.5;
        }
        System.out.printf("Latte price: $%.2f%n", price);
    }

    @Override
    public void visit(Cappuccino cappuccino) {
        double foamExtra = cappuccino.getMilkFoamLevel() * 0.4;
        double price = cappuccino.getBasePrice() + foamExtra;
        System.out.printf("Cappuccino price: $%.2f%n", price);
    }
}
