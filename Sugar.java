package com.coffeeshop.structural.decorator;

/**
 * Concrete decorator that adds a sugar shot to a beverage.
 * <p>
 * Adds {@value #COST} to the base price and appends " + Sugar" to the description.
 */
public class Sugar extends BeverageDecorator {

    private static final double COST = 0.25;

    public Sugar(Beverage wrappedBeverage) {
        super(wrappedBeverage);
    }

    @Override
    public String getDescription() {
        return wrappedBeverage.getDescription() + " + Sugar";
    }

    @Override
    public double cost() {
        return wrappedBeverage.cost() + COST;
    }
}
