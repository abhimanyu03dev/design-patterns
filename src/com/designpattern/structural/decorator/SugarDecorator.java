package com.designpattern.structural.decorator;

public class SugarDecorator extends CoffeeDecorator{
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription()+"Suh=gar";
    }

    @Override
    public double getCost() {
        return coffee.getCost()+80;
    }
}
