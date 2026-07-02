package com.designpattern.structural.bridge;

public class Client {
    static void main() {
        Device deviceSony= new SonyTv();
        Remote remote1= new BasicRemote(deviceSony);
        remote1.power();

        Device smasungDevice= new SamsungTv();
        Remote remote2= new AdvanceRemote(smasungDevice);
        remote2.power();
    }
}
