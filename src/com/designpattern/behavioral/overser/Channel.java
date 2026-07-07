package com.designpattern.behavioral.overser;

public interface Channel {
    void subscribe(Subscriber sub);
    void unSubscribe(Subscriber subscriber);
    void notifySubscribers(String sub);
}
