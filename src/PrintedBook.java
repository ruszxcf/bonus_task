package com.library.model;

public class PrintedBook extends Book {

    private int pages;

    public PrintedBook() {}

    public PrintedBook(int id, String title, String author, double price, int pages) {
        super(id, title, author, price);
        this.pages = pages;
    }

    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }
}
