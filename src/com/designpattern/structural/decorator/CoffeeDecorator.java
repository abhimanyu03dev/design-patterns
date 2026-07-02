package com.designpattern.structural.decorator;

public abstract class  CoffeeDecorator  implements  Coffee{

    protected  Coffee coffee;
    public CoffeeDecorator(Coffee coffee){
        this.coffee=coffee;
    }
}
/**
 * protected Coffee coffee;
 * This means...
 * A decorator contains another Coffee object.
 * Not extends.
 * Contains.
 * This is called Composition.
 */