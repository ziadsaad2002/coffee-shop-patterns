package com.coffeeshop.structural.decorator;

/**
 * Concrete decorator that adds whipped cream topping to a beverage.
 * <p>
 * Adds {@value #COST} to the base price and appends " + Whipped Cream" to
 * the description.
 */
public class WhippedCream extends BeverageDecorator {

    private static final double COST = 0.50;

    public WhippedCream(Beverage wrappedBeverage) {
        super(wrappedBeverage);
    }

    @Override
    public String getDescription() {
        return wrappedBeverage.getDescription() + " + Whipped Cream";
    }

    @Override
    public double cost() {
        return wrappedBeverage.cost() + COST;
    }
}
