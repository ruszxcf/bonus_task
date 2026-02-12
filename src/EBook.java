package com.library.model;

public class EBook extends Book {

    private String format;

    public EBook() {}

    public EBook(int id, String title, String author, double price, String format) {
        super(id, title, author, price);
        this.format = format;
    }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
}
