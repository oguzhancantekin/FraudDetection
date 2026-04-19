package com.oguzhan.fraud.controller;

import com.oguzhan.fraud.dto.TransactionRequest;
import com.oguzhan.fraud.model.Transaction;
import com.oguzhan.fraud.service.FraudDetectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final FraudDetectionService fraudDetectionService;

    @Autowired
    public TransactionController(FraudDetectionService fraudDetectionService) {
        this.fraudDetectionService = fraudDetectionService;
    }

    @PostMapping("/process")
    public ResponseEntity<Transaction> process(@RequestBody TransactionRequest request) {
        Transaction result = fraudDetectionService.processTransaction(request);
        return ResponseEntity.ok(result);
    }
}
