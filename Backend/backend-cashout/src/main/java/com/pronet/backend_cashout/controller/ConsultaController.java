package com.pronet.backend_cashout.controller;

import com.pronet.backend_cashout.client.ConsultaClient;
import com.pronet.backend_cashout.entity.Transaction;
import com.pronet.backend_cashout.request.ConsultaRequest;
import com.pronet.backend_cashout.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ConsultaController {

    private final ConsultaClient consultaClient;
    private final TransactionService transactionService;

    public ConsultaController(ConsultaClient consultaClient, TransactionService transactionService) {
        this.consultaClient = consultaClient;
        this.transactionService = transactionService;
    }

    @PostMapping("/consulta")
    public Map<String, Object> consulta(@RequestBody ConsultaRequest consultaRequest) {
        Map<String, Object> response = consultaClient.consultar(consultaRequest);

        Transaction transaction = new Transaction();
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setIdentifier1(consultaRequest.getStrIdentificador01());
        transaction.setIdentifier2(consultaRequest.getStrIdentificador02());
        transaction.setIdentifier3(consultaRequest.getStrIdentificador03());
        transaction.setAmount(consultaRequest.getDblCashAmount());
        transaction.setStatus(String.valueOf(response.get("strResponseCode")));
        transaction.setMessage(String.valueOf(response.get("strResponseMessage")));

        transactionService.save(transaction);

        return response;
    }
}