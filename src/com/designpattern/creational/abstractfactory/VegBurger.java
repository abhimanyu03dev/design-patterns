package com.designpattern.creational.abstractfactory;

public class VegBurger implements Burger{
    @Override
    public void eat() {
        System.out.println("We are eating vegBurger");
    }
}
