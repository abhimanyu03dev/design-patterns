package com.designpattern.behavioral.chainofresponsibility;

public class Client {
    public static void main(String[] args){

        Handler executive =
                new Executive();

        Handler manager =
                new Manager();


        executive.setNext(manager);


        executive.handle("CRITICAL");
    }
}
