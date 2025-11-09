package coffee.visitor;

import coffee.model.*;


public interface CoffeeVisitor {
    void visit(Espresso espresso);
    void visit(Latte latte);
    void visit(Cappuccino cappuccino);
}
