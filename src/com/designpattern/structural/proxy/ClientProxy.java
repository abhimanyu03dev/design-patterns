package com.designpattern.structural.proxy;

public class ClientProxy {
    static void main() {
        Room room = new RoomProxy(false);
        room.accessRoom();
        System.out.println("-----------------------");
        Room adminRoom= new RoomProxy(true);
        adminRoom.accessRoom();
    }
}
