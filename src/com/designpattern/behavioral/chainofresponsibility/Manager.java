package com.designpattern.behavioral.chainofresponsibility;

public class Manager extends SupportHandler{
    @Override
    public void handle(String issue) {
        if(issue.equals("CRITICAL")){

            System.out.println(
                    "Manager solved issue"
            );

        } else if(next != null){

            next.handle(issue);
        }
    }
}
