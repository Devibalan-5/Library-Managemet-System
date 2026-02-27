package com.library.library_management.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.library.library_management.model.Book;

import java.util.List;
import java.util.Optional;
 
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Find books by title (partial match, case-insensitive)
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Find books by author
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Find book by ISBN
    Optional<Book> findByIsbn(String isbn);

    // Find all available books (available > 0)
    List<Book> findByAvailableGreaterThan(int available);

    // Find books by genre
    List<Book> findByGenreIgnoreCase(String genre);
}