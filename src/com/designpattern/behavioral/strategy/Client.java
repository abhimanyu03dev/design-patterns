package com.designpattern.behavioral.strategy;

public class Client {
    static void main() {
    PaymentContext paymentContext= new PaymentContext(new UpiPayment());
        paymentContext.makePayment(1000);
        paymentContext= new PaymentContext(new CreditCardPayment());
        paymentContext.makePayment(2000);
        paymentContext= new PaymentContext(new Walletpayment());
        paymentContext.makePayment(5000);
    }
}
