package com.library.library_management.repository;


import com.library.library_management.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Get all transactions for a specific user
    List<Transaction> findByUser(User user);

    // Get all transactions for a specific book
    List<Transaction> findByBook(Book book);

    // Get all currently ISSUED transactions
    List<Transaction> findByStatus(Transaction.Status status);

    // Get all transactions for a specific user filtered by status
    List<Transaction> findByUserAndStatus(User user, Transaction.Status status);
}