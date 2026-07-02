package com.designpattern.structural.flyweight;

public class TreeType  implements Tree {
    private String image;
    public TreeType(String image ){
        this.image= image;
    }

    @Override
    public void display(int x, int y){
        System.out.println(image+"at "+x+"and"+y);
    }

}
