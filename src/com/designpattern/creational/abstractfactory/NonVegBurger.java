package com.designpattern.creational.abstractfactory;

public class NonVegBurger implements Burger{
    @Override
    public void eat() {
        System.out.println("I am eating nonVegBurger");
    }
}
