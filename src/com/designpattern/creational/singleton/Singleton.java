package com.designpattern.creational.singleton;

public class Singleton {
//    --------------------------------------
//    Example of the Lazy initialization
//    -----------------------------------------
    private static Singleton instance;
    private Singleton(){}
    public static Singleton  getLazyinitilation(){
        if(instance== null){
            instance= new Singleton();
        }
          return instance;
    }

    //    --------------------------------------
//    Example of the Eger initialization
//    -----------------------------------------
    public static final Singleton INSTNCE= new Singleton();

    public static Singleton getEgarInitilization(){
        return  INSTNCE;
    }

    static void main() {
        Singleton eger= Singleton.getEgarInitilization();
        Singleton lazy= Singleton.getLazyinitilation();
        Singleton eger1= Singleton.getEgarInitilization();
        Singleton lazy2= Singleton.getLazyinitilation();

        System.out.println(eger1==eger);
        System.out.println(lazy2==lazy);
//-------------------------------------------------------
//        For singleton pattern Best Use  of ENUM its Recomendet
// ------------------------------------------------------------
        SingletonEnum s1=SingletonEnum.INSTANCE;
        SingletonEnum s2=SingletonEnum.INSTANCE;
        System.out.println(s1==s2);

    }

}
