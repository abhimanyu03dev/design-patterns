package com.designpattern.structural.bridge;

public class SamsungTv implements Device{
    @Override
    public void turnOn() {
        System.out.println("Samsung Tv On:");
    }

    @Override
    public void tunOff() {
        System.out.println("Samsung TV OFF:");
    }
}
