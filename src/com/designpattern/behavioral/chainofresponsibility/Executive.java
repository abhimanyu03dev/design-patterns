package com.designpattern.behavioral.chainofresponsibility;

public class Executive extends SupportHandler{
    @Override
    public void handle(String issue) {
        if(issue.equals("NORMAL")){
            System.out.println(
                    "Executive solved issue"
            );

        } else if(next != null){

            next.handle(issue);
        }
    }
}
