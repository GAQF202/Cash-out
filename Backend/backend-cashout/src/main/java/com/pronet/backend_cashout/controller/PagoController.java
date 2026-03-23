package com.pronet.backend_cashout.controller;

import com.pronet.backend_cashout.client.PagoClient;
import com.pronet.backend_cashout.entity.Transaction;
import com.pronet.backend_cashout.request.PagoRequest;
import com.pronet.backend_cashout.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PagoController {

    private final PagoClient pagoClient;
    private final TransactionService transactionService;

    public PagoController(PagoClient pagoClient, TransactionService transactionService) {
        this.pagoClient = pagoClient;
        this.transactionService = transactionService;
    }

    @PostMapping("/pago")
    public Map<String, Object> pago(@RequestBody PagoRequest pagoRequest) {
        Map<String, Object> response = pagoClient.pagar(pagoRequest);

        Transaction transaction = new Transaction();
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setIdentifier1(pagoRequest.getStrIdentificador01());
        transaction.setIdentifier2(pagoRequest.getStrIdentificador02());
        transaction.setIdentifier3(pagoRequest.getStrIdentificador03());
        transaction.setAmount(pagoRequest.getDblCashAmount());
        transaction.setStatus(String.valueOf(response.get("strResponseCode")));
        transaction.setMessage(String.valueOf(response.get("strResponseMessage")));

        transactionService.save(transaction);

        return response;
    }
}