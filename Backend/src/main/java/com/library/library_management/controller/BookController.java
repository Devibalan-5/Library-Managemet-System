package com.library.library_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.library.library_management.model.Book;
import com.library.library_management.service.BookService;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "http://localhost:3000")  // Allow React frontend
public class BookController {

    @Autowired
    private BookService bookService;

    // ─── GET ALL BOOKS ───────────────────────────────────────────
    // GET http://localhost:8081/api/books
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }

    // ─── GET BOOK BY ID ──────────────────────────────────────────
    // GET http://localhost:8081/api/books/1
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        try {
            Book book = bookService.getBookById(id);
            return ResponseEntity.ok(book);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── ADD NEW BOOK ────────────────────────────────────────────
    // POST http://localhost:8081/api/books
    // Body: { "title": "Java", "author": "James", "isbn": "123", "genre": "Tech", "quantity": 5 }
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

    // ─── UPDATE BOOK ─────────────────────────────────────────────
    // PUT http://localhost:8081/api/books/1
    // Body: { "title": "Updated Title", "author": "Updated Author", "quantity": 10 }
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
        try {
            Book updatedBook = bookService.updateBook(id, book);
            return ResponseEntity.ok(updatedBook);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── DELETE BOOK ─────────────────────────────────────────────
    // DELETE http://localhost:8081/api/books/1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        try {
            bookService.deleteBook(id);
            return ResponseEntity.ok("Book deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── SEARCH BY TITLE ─────────────────────────────────────────
    // GET http://localhost:8081/api/books/search/title?title=java
    @GetMapping("/search/title")
    public ResponseEntity<List<Book>> searchByTitle(@RequestParam String title) {
        List<Book> books = bookService.searchByTitle(title);
        return ResponseEntity.ok(books);
    }

    // ─── SEARCH BY AUTHOR ────────────────────────────────────────
    // GET http://localhost:8081/api/books/search/author?author=james
    @GetMapping("/search/author")
    public ResponseEntity<List<Book>> searchByAuthor(@RequestParam String author) {
        List<Book> books = bookService.searchByAuthor(author);
        return ResponseEntity.ok(books);
    }

    // ─── GET AVAILABLE BOOKS ─────────────────────────────────────
    // GET http://localhost:8081/api/books/available
    @GetMapping("/available")
    public ResponseEntity<List<Book>> getAvailableBooks() {
        List<Book> books = bookService.getAvailableBooks();
        return ResponseEntity.ok(books);
    }
}
