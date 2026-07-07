package com.designpattern.behavioral.overser;

public class Client {
    static void main() {
        YoutubeChannel youtubeChannel= new YoutubeChannel();
        Subscriber user1= new User("ABHI");
        Subscriber user2= new User("Rahul");
        youtubeChannel.subscribe(user1);
        youtubeChannel.subscribe(user2);
        youtubeChannel.uplodaVideo("Observer design pattern Tutorial");

    }
}
