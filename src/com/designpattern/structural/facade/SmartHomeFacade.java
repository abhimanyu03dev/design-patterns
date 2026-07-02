package com.designpattern.structural.facade;

public class SmartHomeFacade {

    private SmartTv smartTv;
    private SmartSound smartSound;
    private SmartLedLight smartLedLight;

    public SmartHomeFacade (SmartTv smartTv,SmartSound smartSound,SmartLedLight smartLedLight){
        this.smartLedLight=smartLedLight;
        this.smartSound=smartSound;
        this.smartTv= smartTv;
    }

    //here we are creating one method which is allocate the all facde pattern imlemntations

    public void watchMovies(){
        System.out.println("\n--- Setting up your Movie Night! ---");
        smartLedLight.dimLight(20);
        smartTv.turnOnTV();
        smartTv.takeInput("Netflix");
        smartSound.turnOnSoundSystem();
        smartSound.incressVolum(15);
        System.out.println("--- Movie is ready to play! ---");
    }
    public  void endMovies(){
        System.out.println("\n--- Cleaning up after Movie Night ---");
        smartLedLight.trunOffLight();
        smartTv.turnOnTV();
        smartSound.trunOffSOundSystem();
        System.out.println("--- Everything is turned off! ---");
    }

}
