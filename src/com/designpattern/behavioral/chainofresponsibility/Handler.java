package com.designpattern.behavioral.chainofresponsibility;

public interface Handler {
    void setNext(Handler handler);
    void handle(String issue);
}
