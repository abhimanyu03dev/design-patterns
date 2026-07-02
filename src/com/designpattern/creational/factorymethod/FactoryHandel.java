package com.designpattern.creational.factorymethod;

public class FactoryHandel {
    static void main() {
        Developer frontend= FactoryOfDeveloper.getDevloper("frontend");
        if(frontend==null) {
            System.out.println("Need to Highring forFront end  Develoiper");
        }else {
            frontend.developCode();

        }
        Developer backEnd= FactoryOfDeveloper.getDevloper("backend");
        if (backEnd != null) {
        backEnd.developCode();
        }else {
            System.out.println("Hi tema lest hire some on who is profencey in backend");
        }

        Developer dba= FactoryOfDeveloper.getDevloper("dba");
        if (dba != null) {
            backEnd.developCode();
        }else {
// if we want mysql then need to create one mysqlclass and ass in Factoery calss as well
            System.out.println("Hi team need to Hire Mysql Developer for DB");
        }

    }
}
