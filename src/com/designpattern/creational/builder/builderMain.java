package com.designpattern.creational.builder;

public class builderMain {
    static void main() {
        Employee emp= new Employee.Builder().name("Abhimanyu")
                .age(28)
                .pin(560037)
                .work("It")
                .build();
        System.out.println(emp);
    }
}
