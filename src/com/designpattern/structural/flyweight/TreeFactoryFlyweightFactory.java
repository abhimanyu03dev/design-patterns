package com.designpattern.structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public class TreeFactoryFlyweightFactory {

    private static  final Map<String,Tree> trees= new HashMap<>();

    public static Tree getTree(String image ){
        if(!trees.containsKey(image)){
            trees.put(image,new TreeType(image));
        }
        return trees.get(image);
    }
}
