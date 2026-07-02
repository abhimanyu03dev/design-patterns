package com.designpattern.behavioral.strategy;

public class UpiPayment implements PaymentStrategy{
    @Override
    public void pay(double amt) {
        System.out.println("Payment done Through the UPI Amount:"+amt+"₹");
    }
}
