package com.example.mse1.service;

import com.example.mse1.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Service class managing business logic and in-memory storage for Book records.
 */
@Service
public class BookService {

    private final Map<Integer, Book> bookRepository = new ConcurrentHashMap<>();

    public BookService() {
        // Pre-populate with initial sample records
        addBook(new Book(1, "Fundamentals of Computer Networks", "Alice Smith", "Computer Science", 5));
        addBook(new Book(2, "Database Systems and Architecture", "Bob Johnson", "Information Technology", 4));
        addBook(new Book(3, "Object-Oriented Software Design", "Charlie Brown", "Software Engineering", 6));
    }

    /**
     * Add a new book. Auto-generates an ID if not provided.
     */
    public Book addBook(Book book) {
        if (book.getId() == null) {
            int nextId = bookRepository.keySet().stream().mapToInt(Integer::intValue).max().orElse(0) + 1;
            book.setId(nextId);
        }
        bookRepository.put(book.getId(), book);
        return book;
    }

    /**
     * Retrieve all books.
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(bookRepository.values());
    }

    /**
     * Retrieve a specific book by its ID.
     */
    public Optional<Book> getBookById(Integer id) {
        return Optional.ofNullable(bookRepository.get(id));
    }

    /**
     * Update details of an existing book: title, author, category, availableCopies.
     */
    public Optional<Book> updateBook(Integer id, Book bookDetails) {
        Book existingBook = bookRepository.get(id);
        if (existingBook != null) {
            existingBook.setTitle(bookDetails.getTitle());
            existingBook.setAuthor(bookDetails.getAuthor());
            existingBook.setCategory(bookDetails.getCategory());
            existingBook.setAvailableCopies(bookDetails.getAvailableCopies());
            return Optional.of(existingBook);
        }
        return Optional.empty();
    }

    /**
     * Delete a book by its ID.
     * Returns true if the book existed and was removed, false otherwise.
     */
    public boolean deleteBook(Integer id) {
        return bookRepository.remove(id) != null;
    }
}
