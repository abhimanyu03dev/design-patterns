package com.designpattern.structural.adapter.example2;

public class AdapterMain {
    static void main() {
        OldMedia oldMedia= new OldMedia();
        MediaAdapter mediaAdapter= new MediaAdapter(oldMedia);
        mediaAdapter.runMP4Media();

    }
}
