package com.designpattern.structural.bridge;

public class AdvanceRemote extends Remote{


    public AdvanceRemote(Device device) {
        super(device);
    }

    @Override
    public void power() {
        device.tunOff();
    }
}
