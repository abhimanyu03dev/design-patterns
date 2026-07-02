package com.designpattern.structural.composite;

public class File implements  FileSystem{
   private String name;

   public File(String name){
       this.name= name;
   }

    @Override
    public void display() {
        System.out.println("file :"+name);
    }
}
