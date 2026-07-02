package com.designpattern.creational.abstractfactory;

public class ClientAccesMain {
    static void main() {
        AbstractFactoryKFC vegfactory= new Vegfactory();
        Burger bn1=vegfactory.createBurger();
        Drink d1=vegfactory.createDrink();
     bn1.eat();
     d1.drink();
        AbstractFactoryKFC Nonvegfactory= new NonVegFactory();
       Burger bg= Nonvegfactory.createBurger();
        Drink dg=Nonvegfactory.createDrink();

        bg.eat();
        dg.drink();
    }
}
