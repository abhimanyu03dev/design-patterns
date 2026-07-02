package com.designpattern.creational.abstractfactory;

public class NonVegFactory implements AbstractFactoryKFC{
    @Override
    public Drink createDrink() {
        return new FentaDrink();
    }

    @Override
    public Burger createBurger() {
        return new NonVegBurger();
    }
}
