package com.springboot.interview.basic.llddesignpattern.decoratorpattern;

public class BasicRental implements RentalService {

    private final double baseCost;
    private final String carModel;

    public BasicRental(double baseCost, String carModel) {
        this.baseCost = baseCost;
        this.carModel = carModel;
    }

    @Override
    public double cost() {
        return baseCost;
    }

    @Override
    public String description() {
        return "Basic rental for " + carModel;
    }
}