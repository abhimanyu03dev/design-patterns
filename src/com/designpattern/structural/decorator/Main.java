package com.designpattern.structural.decorator;

public class Main {
    static void main() {
        Coffee coffee= new SimpleCoffe();
        coffee= new MilkDecorator(coffee);
        coffee= new SugarDecorator(coffee);
        System.out.println(coffee.getCost());
        System.out.println(coffee.getDescription());
    }
}
