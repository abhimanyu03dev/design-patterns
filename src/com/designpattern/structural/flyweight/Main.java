package com.designpattern.structural.flyweight;

public class Main {
    static void main() {
        Tree tree1= TreeFactoryFlyweightFactory.getTree("ABHI");
        Tree tree2= TreeFactoryFlyweightFactory.getTree("ABHI");

        tree2.display(10,20);
        tree2.display(30,50);
        System.out.println(tree2==tree1);
    }
}
