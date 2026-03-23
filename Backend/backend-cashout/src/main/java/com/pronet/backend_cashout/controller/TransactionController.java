package com.pronet.backend_cashout.controller;

import com.pronet.backend_cashout.entity.Transaction;
import com.pronet.backend_cashout.service.TransactionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/api/transacciones")
    public List<Transaction> getTransactions() {
        return transactionService.findAll();
    }
}