package coffee.model;

import coffee.visitor.CoffeeVisitor;


public interface Coffee {
    void accept(CoffeeVisitor visitor);
}
