package com.designpattern.structural.decorator;

public class SimpleCoffe implements  Coffee{
    @Override
    public String getDescription() {
        return "This is simple coffee";
    }

    @Override
    public double getCost() {
        return 100;
    }
}
