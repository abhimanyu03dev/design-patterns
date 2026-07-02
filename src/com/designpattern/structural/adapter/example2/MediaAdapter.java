package com.designpattern.structural.adapter.example2;

public class MediaAdapter implements AdvanceMediaPlayer{

    private OldMedia oldMedia;

    public  MediaAdapter(OldMedia oldMedia){
        this.oldMedia=oldMedia;
    }
    @Override
    public void runMP4Media() {
        System.out.println(" I am running Mp4");
        System.out.println("Also i can run form new media MP3");
        oldMedia.runMP3Media();

    }
}
