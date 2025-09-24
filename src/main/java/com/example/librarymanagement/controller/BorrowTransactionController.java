package com.example.librarymanagement.controller;

import com.example.librarymanagement.dto.BorrowTransactionDTO;
import com.example.librarymanagement.entity.BorrowTransaction;
import com.example.librarymanagement.service.BorrowTransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrow")
public class BorrowTransactionController {
    private final BorrowTransactionService borrowTransactionService;

    public BorrowTransactionController(BorrowTransactionService borrowTransactionService) {
        this.borrowTransactionService = borrowTransactionService;
    }

    @GetMapping
    public List<BorrowTransactionDTO> getAllTransactions() {
        return borrowTransactionService.getAllTransactions();
    }

    @PostMapping
    public ResponseEntity<BorrowTransactionDTO> borrowBook(
            @RequestParam String borrowerName,
            @RequestParam Long bookId) {
        return ResponseEntity.ok(borrowTransactionService.borrowBook(borrowerName, bookId));
    }

    @PutMapping("/return/{transactionId}")
    public ResponseEntity<BorrowTransactionDTO> returnBook(@PathVariable Long transactionId) {
        return ResponseEntity.ok(borrowTransactionService.returnBook(transactionId));
    }

    @GetMapping("/borrower")
    public List<BorrowTransactionDTO> findByBorrower(@RequestParam String name) {
        return borrowTransactionService.findByBorrower(name);
    }

    @GetMapping("/status")
    public List<BorrowTransactionDTO> findByStatus(@RequestParam BorrowTransaction.Status status) {
        return borrowTransactionService.findByStatus(status);
    }
}
