package com.designpattern.behavioral.overser;

public class User implements Subscriber{

    private String name;
    public User(String name){
        this.name=name;
    }
    @Override
    public void updateVideo(String updateTitle) {
        System.out.println(name+"Got Notification"+updateTitle);
    }
}
