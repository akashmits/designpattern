package com.springboot.interview.basic.llddesignpattern.decoratorpattern;

//https://programmingappliedai.substack.com/p/design-patterns-to-be-used-in-car?r=4ayb7z&utm_campaign=post&utm_medium=web&triedRedirect=true

public class DecoratorMain {

    public static void main(String[] args) {
        RentalService rental = new BasicRental(50.0, "Toyota Camry");
        //50
        rental = new NavigationDecorator(rental);
        //60


        rental = new InsuranceDecorator(rental);
        //75

        rental = new RoadsideAssistanceDecorator(rental);
        //83
        System.out.println("Cost: " + rental.cost());
        System.out.println("Description: " + rental.description());
    }
}