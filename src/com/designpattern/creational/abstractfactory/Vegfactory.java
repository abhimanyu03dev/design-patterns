package com.designpattern.creational.abstractfactory;

public class Vegfactory implements AbstractFactoryKFC{
    @Override
    public Burger createBurger() {
        return new VegBurger();
    }

    @Override
    public Drink createDrink() {
        return new CokeDrink();
    }
}
