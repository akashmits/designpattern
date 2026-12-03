package com.springboot.interview.basic.llddesignpattern.decoratorpattern;

public class NavigationDecorator extends RentalDecorator {

    private static final double NAVIGATION_COST = 10.0;

    public NavigationDecorator(RentalService rentalService) {
        super(rentalService);
    }

    @Override
    protected double getExtraCost() {
        return NAVIGATION_COST;
    }

    @Override
    protected String getExtraDescription() {
        return ", with navigation";
    }
}