package com.library.patterns;

import com.library.model.*;

public class BookBuilder {

    private int id;
    private String title;
    private String author;
    private double price;
    private String format;
    private int pages;

    public BookBuilder id(int id){
        this.id = id;
        return this;
    }

    public BookBuilder title(String title){
        this.title = title;
        return this;
    }

    public BookBuilder author(String author){
        this.author = author;
        return this;
    }

    public BookBuilder price(double price){
        this.price = price;
        return this;
    }

    public BookBuilder format(String format){
        this.format = format;
        return this;
    }

    public BookBuilder pages(int pages){
        this.pages = pages;
        return this;
    }

    public EBook buildEBook(){
        return new EBook(id,title,author,price,format);
    }

    public PrintedBook buildPrintedBook(){
        return new PrintedBook(id,title,author,price,pages);
    }
}
