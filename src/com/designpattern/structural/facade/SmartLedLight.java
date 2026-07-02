package com.designpattern.structural.facade;

public class SmartLedLight {

    public void turOnLight(){
        System.out.println("SMART LED LIFHT IS TUN ON");
    }
    public void trunOffLight(){
        System.out.println("Led Light is TUNOFF");
    }

    public void dimLight(int percentage){
        System.out.println(" I have increess light voltage"+percentage);
    }

}
