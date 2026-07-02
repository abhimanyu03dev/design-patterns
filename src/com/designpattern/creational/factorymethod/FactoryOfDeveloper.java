package com.designpattern.creational.factorymethod;

public class FactoryOfDeveloper {

    public static Developer getDevloper(String devType){
        if("FRONTEND".equalsIgnoreCase(devType)){
            return new FrontendDevloper();
        }
        if("BACKEND".equalsIgnoreCase(devType)){
            return new BackEndDeveloper();
        }
        return  null;
    }
}
