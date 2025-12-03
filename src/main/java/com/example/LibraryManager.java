package com.example;

import java.io.*;
import java.util.*;

public class LibraryManager {
    
    private static final String BOOKS_FILE = "books.dat";

    @SuppressWarnings("unchecked")
    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();
        File file = new File(BOOKS_FILE);
        
        if (!file.exists()) {
            return books;
        }
        
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            books = (ArrayList<Book>) input.readObject();
        } catch (FileNotFoundException e) {
            System.err.println("Books file not found: " + e.getMessage());
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error reading books file: " + e.getMessage());
        }
        
        return books;
    }
    
    public static boolean saveBooks(ArrayList<Book> books) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(BOOKS_FILE))) {
            output.writeObject(books);
            return true;
        } catch (IOException e) {
            System.err.println("Error writing to books file: " + e.getMessage());
            return false;
        }
    }
    
    public static boolean addBook(ArrayList<Book> books, Book book) {
        books.add(book);
        return saveBooks(books);
    }
    
    public static int getTotalBooks(ArrayList<Book> books) {
        return books.size();
    }
    
    public static int getBorrowedBooks(ArrayList<Book> books) {
        int count = 0;
        for (Book book : books) {
            if (book.isBorrowed()) {
                count++;
            }
        }
        return count;
    }
    
    public static int getAvailableBooks(ArrayList<Book> books) {
        return getTotalBooks(books) - getBorrowedBooks(books);
    }
}
