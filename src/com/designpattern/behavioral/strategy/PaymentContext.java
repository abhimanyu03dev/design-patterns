package com.designpattern.behavioral.strategy;
// this class is mot importent context working as a bridge bw client and strategy
public class PaymentContext {

    private PaymentStrategy paymentStrategy;

    public PaymentContext(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void makePayment(double amt){
        System.out.println("Calling context class");
        paymentStrategy.pay(amt);
    }
}
