package com.coffeeshop.structural.decorator;

/**
 * Concrete decorator that adds an extra espresso shot to a beverage.
 * <p>
 * Adds {@value #COST} per shot to the base price and appends " + Extra Shot"
 * to the description.
 */
public class ExtraShot extends BeverageDecorator {

    private static final double COST = 0.80;

    public ExtraShot(Beverage wrappedBeverage) {
        super(wrappedBeverage);
    }

    @Override
    public String getDescription() {
        return wrappedBeverage.getDescription() + " + Extra Shot";
    }

    @Override
    public double cost() {
        return wrappedBeverage.cost() + COST;
    }
}
