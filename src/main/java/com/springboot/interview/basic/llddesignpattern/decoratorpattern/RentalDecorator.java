package com.springboot.interview.basic.llddesignpattern.decoratorpattern;

public abstract class RentalDecorator implements RentalService {

    protected final RentalService rentalService;

    public RentalDecorator(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @Override
    public double cost() {
        return rentalService.cost() + getExtraCost();
    }

    @Override
    public String description() {
        return rentalService.description() + getExtraDescription();
    }

    protected abstract double getExtraCost();

    protected abstract String getExtraDescription();
}