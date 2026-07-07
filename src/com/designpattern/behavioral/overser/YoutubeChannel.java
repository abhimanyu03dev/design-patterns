package com.designpattern.behavioral.overser;

import java.util.ArrayList;
import java.util.List;

public class YoutubeChannel  implements  Channel{
    List<Subscriber> subscriberList= new ArrayList<>();

    @Override
    public void subscribe(Subscriber sub) {
    subscriberList.add(sub);
    }

    @Override
    public void unSubscribe(Subscriber subscriber) {
    subscriberList.remove(subscriber);
    }

    @Override
    public void notifySubscribers(String video) {
    for(Subscriber sub1:subscriberList){
        sub1.updateVideo(video);
    }
    }
    public void uplodaVideo(String video){
        System.out.println("Uploaded:"+video);
      notifySubscribers(video);
    }
}
