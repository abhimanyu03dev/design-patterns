package com.designpattern.behavioral.strategy;

public class Walletpayment implements  PaymentStrategy{
    @Override
    public void pay(double amt) {
        System.out.println("payment done bny the wallet:"+amt+"₹");
    }
}
