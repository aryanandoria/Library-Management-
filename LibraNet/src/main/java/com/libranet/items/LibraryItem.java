package com.libranet.items;


import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,          // use a name to distinguish subclasses
    include = JsonTypeInfo.As.PROPERTY,  // include in JSON as a property
    property = "itemType"                // matches your JSON field "itemType"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Book.class, name = "Book"),
    @JsonSubTypes.Type(value = Audiobook.class, name = "Audiobook"),
    @JsonSubTypes.Type(value = EMagazine.class, name = "EMagazine")
})
public abstract class LibraryItem {
    protected int id;
    protected String title;
    protected String author;
    protected boolean available = true;


    public LibraryItem() {}

    public LibraryItem(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }



    public void borrowItem() {
        if (!available) {
            throw new IllegalStateException("Item already borrowed: " + title);
        }
        available = false;
    }

    public void returnItem() {
        if (available) {
            throw new IllegalStateException("Item was not borrowed: " + title);
        }
        available = true;
    }
    public void setId(int id) {
        this.id = id;
    }


    public abstract String getItemType();

    @Override
    public String toString() {
        return "[" + getItemType() + "] " + title + " by " + author +
                " (ID: " + id + ") " + (available ? "Available" : "Borrowed");
    }
}