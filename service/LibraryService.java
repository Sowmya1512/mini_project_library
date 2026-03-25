
// import java.util.*;
// public class LibraryService {
//     private List<Book> books = new ArrayList<>();
//     public void addBook(Book b){ books.add(b); }
//     public List<Book> getAll(){ return books; }
// }


package service;

import model.Book;
import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book search(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    public boolean issueBook(int id) {
        Book b = search(id);
        if (b != null && !b.isIssued()) {
            b.setIssued(true);
            return true;
        }
        return false;
    }

    public boolean returnBook(int id) {
        Book b = search(id);
        if (b != null && b.isIssued()) {
            b.setIssued(false);
            return true;
        }
        return false;
    }
}