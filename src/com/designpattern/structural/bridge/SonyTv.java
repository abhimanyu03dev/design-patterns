package com.designpattern.structural.bridge;

public class SonyTv implements  Device{
    @Override
    public void turnOn() {
        System.out.println("Sony tv ON::: ");
    }

    @Override
    public void tunOff() {
        System.out.println("Sony Tv OFF::");
    }
}
