package com.designpattern.structural.facade;

public class SmartSound {

    public void turnOnSoundSystem(){
        System.out.println("SOund System is turn on ");
    }

    public  void incressVolum(int vol){
        System.out.println("SOund voulm High......."+vol);
    }

    public void trunOffSOundSystem(){
        System.out.println("Sound System TURN OFF");
    }
}
