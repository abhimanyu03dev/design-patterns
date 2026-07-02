package com.designpattern.structural.bridge;

public class BasicRemote extends  Remote{

    public BasicRemote(Device device){
        super(device);
    }
    @Override
    public void power() {
        device.tunOff();
    }
}
