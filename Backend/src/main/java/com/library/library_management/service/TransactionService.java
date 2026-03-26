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

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with ID: " + id));
    }

    public Transaction issueBook(Long bookId, Long userId) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with ID: " + bookId));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        if (book.getAvailable() <= 0) {
            throw new RuntimeException("Book is not available for issue: " + book.getTitle());
        }

        book.setAvailable(book.getAvailable() - 1);
        bookRepository.save(book);

        Transaction transaction = new Transaction();
        transaction.setBook(book);
        transaction.setUser(user);
        transaction.setIssueDate(LocalDate.now());
        transaction.setStatus(Transaction.Status.ISSUED);

        return transactionRepository.save(transaction);
    }

    public Transaction returnBook(Long transactionId) {

        Transaction transaction = getTransactionById(transactionId);

        if (transaction.getStatus() == Transaction.Status.RETURNED) {
            throw new RuntimeException("Book already returned for transaction ID: " + transactionId);
        }

        transaction.setReturnDate(LocalDate.now());
        transaction.setStatus(Transaction.Status.RETURNED);


        Book book = transaction.getBook();
        book.setAvailable(book.getAvailable() + 1);
        bookRepository.save(book);

        return transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactionsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
        return transactionRepository.findByUser(user);
    }

    public List<Transaction> getTransactionsByBook(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with ID: " + bookId));
        return transactionRepository.findByBook(book);
    }

    public List<Transaction> getIssuedTransactions() {
        return transactionRepository.findByStatus(Transaction.Status.ISSUED);
    }
}