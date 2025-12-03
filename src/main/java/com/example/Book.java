package com.example;

import java.io.Serializable;

public class Book implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String title;
    private String author;
    private int year;
    private boolean borrowed;
    
    public Book(String title, String author, int year, boolean borrowed) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.borrowed = borrowed;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public int getYear() {
        return year;
    }
    
    public boolean isBorrowed() {
        return borrowed;
    }
    
    public void borrow() {
        this.borrowed = true;
    }

    public void returnBook() {
        this.borrowed = false;
    }

    @Override
    public String toString() {
        String status = borrowed ? " [BORROWED]" : " [AVAILABLE]";
        return title + " by " + author + " (" + year + ")" + status;
    }
}
