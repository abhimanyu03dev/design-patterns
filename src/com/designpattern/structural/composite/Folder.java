package com.designpattern.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystem{
    private String name;
    private List<FileSystem> item = new ArrayList<>();
    public Folder(String name){
        this.name=name;
    }
    public void add(FileSystem fileSystem){
        item.add(fileSystem);
    }
    @Override
    public void display() {
        System.out.println("FOlder:"+name);
        for(FileSystem items: item){
            items.display();
        }
    }
}
