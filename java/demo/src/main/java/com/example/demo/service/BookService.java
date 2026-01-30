package com.example.demo.service;

import com.example.demo.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();

    public BookService() {
        // start with an empty list; sample data removed per user request
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void addBook(Book book) {
        // ensure unique id if not set
        if (book.getId() == 0) {
            int nextId = books.stream().mapToInt(Book::getId).max().orElse(0) + 1;
            book.setId(nextId);
        }
        books.add(book);
    }

    public void updateBook(int id, Book updatedBook) {
        Optional<Book> opt = books.stream().filter(b -> b.getId() == id).findFirst();
        opt.ifPresent(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
        });
    }

    public void deleteBook(int id) {
        books.removeIf(b -> b.getId() == id);
    }
}
