package com.designpattern.structural.adapter.example;

public class ChargerAdapter implements CtypeCharge{

    private MacTypeCharge macTypeCharge;
    public ChargerAdapter(MacTypeCharge macTypeCharge){
        this.macTypeCharge=macTypeCharge;
    }
    @Override
    public void chargeCTypeMobile() {

        System.out.println("Doing Ctype Chargeing Mobile");
    macTypeCharge.chargeMacMobiletype();
    }
}
