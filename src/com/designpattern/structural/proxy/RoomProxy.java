package com.designpattern.structural.proxy;

public class RoomProxy implements  Room{
    private ServerRoom serverRoom;
    private boolean isEnable;

    public RoomProxy(boolean isEnable){
        this.isEnable=isEnable;
    }
    @Override
    public void accessRoom() {
   if(!isEnable){
       System.out.println("You are not a admin access denied!");
   }
   if(serverRoom==null){
       serverRoom=new ServerRoom();
   }
   serverRoom.accessRoom();
    }
}
