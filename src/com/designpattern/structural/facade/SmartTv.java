package com.designpattern.structural.facade;

public class SmartTv {

    public void turnOnTV(){
        System.out.println("I am turninng on TV... for wathching  movies");
    }

    public void trunOff(){
        System.out.println("TV.. TurnOFF");
    }
    public void takeInput(String input){
        System.out.println("We are taking some input from "+input);
    }
}
