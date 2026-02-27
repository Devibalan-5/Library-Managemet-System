package com.library.library_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.library.library_management.model.Transaction;
import com.library.library_management.service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:3000")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // ─── GET ALL TRANSACTIONS ────────────────────────────────────
    // GET http://localhost:8080/api/transactions
    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        List<Transaction> transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);
    }

    // ─── GET TRANSACTION BY ID ───────────────────────────────────
    // GET http://localhost:8080/api/transactions/1
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        try {
            Transaction transaction = transactionService.getTransactionById(id);
            return ResponseEntity.ok(transaction);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── ISSUE BOOK ──────────────────────────────────────────────
    // POST http://localhost:8080/api/transactions/issue?bookId=1&userId=1
    @PostMapping("/issue")
    public ResponseEntity<?> issueBook(@RequestParam Long bookId,
                                       @RequestParam Long userId) {
        try {
            Transaction transaction = transactionService.issueBook(bookId, userId);
            return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ─── RETURN BOOK ─────────────────────────────────────────────
    // PUT http://localhost:8080/api/transactions/return/1
    @PutMapping("/return/{transactionId}")
    public ResponseEntity<?> returnBook(@PathVariable Long transactionId) {
        try {
            Transaction transaction = transactionService.returnBook(transactionId);
            return ResponseEntity.ok(transaction);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ─── GET TRANSACTIONS BY USER ────────────────────────────────
    // GET http://localhost:8080/api/transactions/user/1
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getTransactionsByUser(@PathVariable Long userId) {
        try {
            List<Transaction> transactions = transactionService.getTransactionsByUser(userId);
            return ResponseEntity.ok(transactions);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ─── GET TRANSACTIONS BY BOOK ────────────────────────────────
    // GET http://localhost:8080/api/transactions/book/1
    @GetMapping("/book/{bookId}")
    public ResponseEntity<?> getTransactionsByBook(@PathVariable Long bookId) {
        try {
            List<Transaction> transactions = transactionService.getTransactionsByBook(bookId);
            return ResponseEntity.ok(transactions);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ─── GET ALL ISSUED TRANSACTIONS ─────────────────────────────
    // GET http://localhost:8080/api/transactions/issued
    @GetMapping("/issued")
    public ResponseEntity<List<Transaction>> getIssuedTransactions() {
        List<Transaction> transactions = transactionService.getIssuedTransactions();
        return ResponseEntity.ok(transactions);
    }
}