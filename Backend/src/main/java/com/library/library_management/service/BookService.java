package com.library.library_management.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.library_management.model.Book;
import com.library.library_management.repository.BookRepository;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // ─── GET ALL BOOKS ───────────────────────────────────────────
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // ─── GET BOOK BY ID ──────────────────────────────────────────
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with ID: " + id));
    }

    // ─── ADD NEW BOOK ────────────────────────────────────────────
    public Book addBook(Book book) {
        // Set available = quantity when adding a new book
        book.setAvailable(book.getQuantity());
        return bookRepository.save(book);
    }

    // ─── UPDATE BOOK ─────────────────────────────────────────────
    public Book updateBook(Long id, Book updatedBook) {
        Book existingBook = getBookById(id);

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setGenre(updatedBook.getGenre());

        // Adjust available count if quantity changed
        int diff = updatedBook.getQuantity() - existingBook.getQuantity();
        existingBook.setQuantity(updatedBook.getQuantity());
        existingBook.setAvailable(existingBook.getAvailable() + diff);

        return bookRepository.save(existingBook);
    }

    // ─── DELETE BOOK ─────────────────────────────────────────────
    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
    }

    // ─── SEARCH BY TITLE ─────────────────────────────────────────
    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // ─── SEARCH BY AUTHOR ────────────────────────────────────────
    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    // ─── GET AVAILABLE BOOKS ─────────────────────────────────────
    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailableGreaterThan(0);
    }
}