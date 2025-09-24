package com.example.librarymanagement.service;

import com.example.librarymanagement.dto.BorrowTransactionDTO;
import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.entity.BorrowTransaction;
import com.example.librarymanagement.repository.BookRepository;
import com.example.librarymanagement.repository.BorrowTransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowTransactionService {
    private final BorrowTransactionRepository borrowTransactionRepository;
    private final BookRepository bookRepository;

    public BorrowTransactionService(BorrowTransactionRepository borrowTransactionRepository,
                                    BookRepository bookRepository) {
        this.borrowTransactionRepository = borrowTransactionRepository;
        this.bookRepository = bookRepository;
    }

    private BorrowTransactionDTO mapToDTO(BorrowTransaction tx) {
        return BorrowTransactionDTO.builder()
                .id(tx.getId())
                .borrowerName(tx.getBorrowerName())
                .bookId(tx.getBook().getId())
                .bookTitle(tx.getBook().getTitle())
                .borrowDate(tx.getBorrowDate())
                .returnDate(tx.getReturnDate())
                .status(tx.getStatus().name())
                .build();
    }

    public List<BorrowTransactionDTO> getAllTransactions() {
        return borrowTransactionRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public BorrowTransactionDTO borrowBook(String borrowerName, Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        BorrowTransaction tx = BorrowTransaction.builder()
                .borrowerName(borrowerName)
                .book(book)
                .borrowDate(LocalDate.now())
                .status(BorrowTransaction.Status.BORROWED)
                .build();

        return mapToDTO(borrowTransactionRepository.save(tx));
    }

    public BorrowTransactionDTO returnBook(Long transactionId) {
        BorrowTransaction tx = borrowTransactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (tx.getStatus() == BorrowTransaction.Status.RETURNED) {
            throw new RuntimeException("Book already returned");
        }

        tx.setReturnDate(LocalDate.now());
        tx.setStatus(BorrowTransaction.Status.RETURNED);

        return mapToDTO(borrowTransactionRepository.save(tx));
    }

    public List<BorrowTransactionDTO> findByBorrower(String borrowerName) {
        return borrowTransactionRepository.findByBorrowerNameIgnoreCase(borrowerName).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<BorrowTransactionDTO> findByStatus(BorrowTransaction.Status status) {
        return borrowTransactionRepository.findByStatus(status).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
}
