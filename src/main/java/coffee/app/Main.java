package coffee.app;

import coffee.model.*;
import coffee.visitor.*;

import java.util.List;


public class Main {
    public static void main(String[] args) {
        List<Coffee> menu = List.of(
                new Espresso(),
                new Latte(true),
                new Cappuccino(0.7)
        );

        CoffeeVisitor priceCalculator = new PriceCalculator();
        CoffeeVisitor infoPrinter = new CoffeeInfoPrinter();

        System.out.println("=== Coffee Information ===");
        menu.forEach(coffee -> coffee.accept(infoPrinter));

        System.out.println("\n=== Coffee Prices ===");
        menu.forEach(coffee -> coffee.accept(priceCalculator));
    }
}
