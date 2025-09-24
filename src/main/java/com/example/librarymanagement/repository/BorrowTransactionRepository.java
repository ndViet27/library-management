package com.example.librarymanagement.repository;

import com.example.librarymanagement.entity.BorrowTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowTransactionRepository extends JpaRepository<BorrowTransaction, Long> {
    List<BorrowTransaction> findByBorrowerNameIgnoreCase(String borrowerName);
    List<BorrowTransaction> findByStatus(BorrowTransaction.Status status);
}
