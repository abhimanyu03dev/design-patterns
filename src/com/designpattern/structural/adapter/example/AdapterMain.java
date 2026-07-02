package com.designpattern.structural.adapter.example;

public class AdapterMain {
    static void main() {
    MacTypeCharge macTypeCharge= new
            MacTypeCharge();
//    callll

    ChargerAdapter chargerAdapter= new ChargerAdapter(macTypeCharge);
    chargerAdapter.chargeCTypeMobile();

    }

}
