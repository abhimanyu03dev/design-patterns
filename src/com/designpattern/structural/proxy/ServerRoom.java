package com.designpattern.structural.proxy;

public class ServerRoom implements  Room{
    @Override
    public void accessRoom() {
        System.out.println("Wel come the Server room you have access it!:");
    }
}
