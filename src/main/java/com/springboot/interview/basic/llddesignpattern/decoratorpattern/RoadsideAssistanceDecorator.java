package com.springboot.interview.basic.llddesignpattern.decoratorpattern;

public class RoadsideAssistanceDecorator extends RentalDecorator {

    private static final double ROADSIDE_COST = 8.0;

    public RoadsideAssistanceDecorator(RentalService rentalService) {
        super(rentalService);
    }

    @Override
    protected double getExtraCost() {
        return ROADSIDE_COST;
    }

    @Override
    protected String getExtraDescription() {
        return ", with roadside assistance";
    }
}