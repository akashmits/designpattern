package com.springboot.interview.basic.llddesignpattern.decoratorpattern;

public class InsuranceDecorator extends RentalDecorator {

    private static final double INSURANCE_COST = 15.0;

    public InsuranceDecorator(RentalService rentalService) {
        super(rentalService);
    }

    @Override
    protected double getExtraCost() {
        return INSURANCE_COST;
    }

    @Override
    protected String getExtraDescription() {
        return ", with insurance";
    }
}