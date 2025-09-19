package com.libranet.items;

public class Audiobook extends LibraryItem implements Playable {
    private int duration; // in minutes

    public Audiobook(int id, String title, String author, int duration) {
        super(id, title, author);
        this.duration = duration;
    }

    public int getDuration() { return duration; }

    @Override
    public void play() {
        System.out.println("Playing audiobook: " + title + " (" + duration + " mins)");
    }

    @Override
    public String getItemType() {
        return "Audiobook";
    }
}