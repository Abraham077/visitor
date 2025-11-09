package coffee.visitor;

import coffee.model.*;


public class CoffeeInfoPrinter implements CoffeeVisitor {

    @Override
    public void visit(Espresso espresso) {
        System.out.println("Espresso: Strong and classic Italian coffee.");
    }

    @Override
    public void visit(Latte latte) {
        System.out.println("Latte: Smooth espresso with milk" + (latte.hasSyrup() ? " and syrup." : "."));
    }

    @Override
    public void visit(Cappuccino cappuccino) {
        System.out.printf("Cappuccino: Rich coffee with %.0f%% milk foam.%n",
                cappuccino.getMilkFoamLevel() * 100);
    }
}
