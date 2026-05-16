package com.coffeeshop.structural.decorator;

/**
 * Concrete decorator that adds steamed milk to a beverage.
 * <p>
 * Adds {@value #COST} to the base price and appends " + Milk" to the description.
 */
public class Milk extends BeverageDecorator {

    private static final double COST = 0.75;

    public Milk(Beverage wrappedBeverage) {
        super(wrappedBeverage);
    }

    @Override
    public String getDescription() {
        return wrappedBeverage.getDescription() + " + Milk";
    }

    @Override
    public double cost() {
        return wrappedBeverage.cost() + COST;
    }
}
