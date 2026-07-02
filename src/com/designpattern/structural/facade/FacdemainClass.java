package com.designpattern.structural.facade;

public class FacdemainClass {

    static void main() {
        SmartLedLight smartLedLight= new SmartLedLight();
        SmartSound smartSound= new SmartSound();
        SmartTv smartTv= new SmartTv();

        SmartHomeFacade smartHomeFacade= new SmartHomeFacade(smartTv,smartSound,smartLedLight);
        smartHomeFacade.watchMovies();
        smartHomeFacade.endMovies();
    }
}
