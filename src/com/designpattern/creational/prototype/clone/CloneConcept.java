package com.designpattern.creational.prototype.clone;

public class CloneConcept {
    static void main() {
        //shallow copy
        int a[]={1,2,3,4,5,6};
        int [] b=a;// Copy of java object refrences not actual Object
        b[0]=99;// here both variable point the same variable

        for(int mainEr:a){
            System.out.println("this from B Array==(Main Array)"+mainEr);
        }
        for(int ad:b){
            System.out.println("this from B Array==(Copy Array)"+ad);
        }
// we are getting 99 in both of array because of the Shallow copy its copy object refrence
//        not copyied acutal object
//        -------------------------------------------------------
//        now Deep Copy
//        Create Completely New Object both variable should be independent
//        ------------------------------------------------------
        int a1[]={10,20,30,40,50,60};
        int b1[]=a1.clone();//deep copy by clone()
        b1[0]=100;
//        now if we are print both array then we get diffrent Data
        for(int dataa1:a1){
            System.out.println("This is mainarray Deep COpy"+dataa1);
        }
        for(int dataa2:b1){
            System.out.println("This is duplicate Array for Deep COpy"+dataa2);
        }



    }


}
