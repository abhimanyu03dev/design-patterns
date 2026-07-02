package com.designpattern.behavioral.strategy;

public class CreditCardPayment implements  PaymentStrategy{
    @Override
    public void pay(double amt) {
        System.out.println("Payment done by the Credit card:"+amt+"₹");
    }
}
