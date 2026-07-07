package com.designpattern.behavioral.chainofresponsibility;

public abstract  class  SupportHandler implements Handler{
    protected  Handler next;
    public void  setNext(Handler handler){
        this.next=handler;
    }
}
