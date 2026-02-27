package com.library.library_management.service;

import com.library.library_management.model.*;
import com.library.library_management.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    // ─── GET ALL TRANSACTIONS ────────────────────────────────────
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // ─── GET TRANSACTION BY ID ───────────────────────────────────
    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with ID: " + id));
    }

    // ─── ISSUE BOOK ──────────────────────────────────────────────
    public Transaction issueBook(Long bookId, Long userId) {

        // Step 1: Fetch book and user
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with ID: " + bookId));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        // Step 2: Check if book is available
        if (book.getAvailable() <= 0) {
            throw new RuntimeException("Book is not available for issue: " + book.getTitle());
        }

        // Step 3: Decrease available count
        book.setAvailable(book.getAvailable() - 1);
        bookRepository.save(book);

        // Step 4: Create and save transaction
        Transaction transaction = new Transaction();
        transaction.setBook(book);
        transaction.setUser(user);
        transaction.setIssueDate(LocalDate.now());
        transaction.setStatus(Transaction.Status.ISSUED);

        return transactionRepository.save(transaction);
    }

    // ─── RETURN BOOK ─────────────────────────────────────────────
    public Transaction returnBook(Long transactionId) {

        // Step 1: Fetch transaction
        Transaction transaction = getTransactionById(transactionId);

        // Step 2: Check if already returned
        if (transaction.getStatus() == Transaction.Status.RETURNED) {
            throw new RuntimeException("Book already returned for transaction ID: " + transactionId);
        }

        // Step 3: Update transaction status and return date
        transaction.setReturnDate(LocalDate.now());
        transaction.setStatus(Transaction.Status.RETURNED);

        // Step 4: Increase available count of the book
        Book book = transaction.getBook();
        book.setAvailable(book.getAvailable() + 1);
        bookRepository.save(book);

        return transactionRepository.save(transaction);
    }

    // ─── GET TRANSACTIONS BY USER ────────────────────────────────
    public List<Transaction> getTransactionsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
        return transactionRepository.findByUser(user);
    }

    // ─── GET TRANSACTIONS BY BOOK ────────────────────────────────
    public List<Transaction> getTransactionsByBook(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with ID: " + bookId));
        return transactionRepository.findByBook(book);
    }

    // ─── GET CURRENTLY ISSUED TRANSACTIONS ───────────────────────
    public List<Transaction> getIssuedTransactions() {
        return transactionRepository.findByStatus(Transaction.Status.ISSUED);
    }
}