package model;

import java.util.ArrayList;

public class BookingManager {
    ArrayList<Book> books;

    public BookingManager() {
        books = new ArrayList<>();
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public boolean addBook(String isbn, String title, boolean available) {
        for(Book book : books){
            if(book.getIsbn().equals(isbn)){
                return false;
            }
        }
        return books.add(new Book(isbn, title, available));
    }

    public Book searchBook(String isbn) throws NullPointerException {
        for(Book book : books){
            if(book.getIsbn().equals(isbn)){
                return book;
            }
        }

        if (books.isEmpty()){
            throw new NullPointerException();
        }
        return null;
    }

    public boolean reserveBook(String  isbn) throws NullPointerException {
        for(Book book : books){
            if(book.getIsbn().equals(isbn)){
                if(book.isAvailable()){
                    return true;
                }
            }
        }

        if(books.isEmpty()){
            throw new NullPointerException();
        }

        return false;
    }

    public int countAvailableBooks() throws NullPointerException {
        int count = 0;
        for(Book book : books){
            if(book.isAvailable()){
                count ++;
            }
        }

        if(books.isEmpty()){
            throw new NullPointerException();
        }

        return count;
    }
}
