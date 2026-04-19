package com.oguzhan.fraud.service;

import com.oguzhan.fraud.dto.AiPredictionResponse;
import com.oguzhan.fraud.dto.TransactionRequest;
import com.oguzhan.fraud.model.Transaction;
import com.oguzhan.fraud.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class FraudDetectionService {

    private final TransactionRepository repository;
    private final WebClient webClient;

    @Autowired
    public FraudDetectionService(TransactionRepository repository) {
        this.repository = repository;
        this.webClient = WebClient.builder().baseUrl("http://localhost:8000").build();
    }

    public Transaction processTransaction(TransactionRequest request) {
        // 1. Prepare data for AI service
        Map<String, Object> body = new HashMap<>();
        body.put("v_features", request.getVFeatures());
        body.put("amount", request.getAmount());

        // 2. Call AI Service
        AiPredictionResponse aiResponse = webClient.post()
                .uri("/predict")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(AiPredictionResponse.class)
                .block(); // Blocking for simplicity in this initial version

        // 3. Save to database
        Transaction transaction = Transaction.builder()
                .transactionId(request.getTransactionId())
                .amount(request.getAmount())
                .timestamp(LocalDateTime.now())
                .vFeatures(request.getVFeatures())
                .isFraud(aiResponse.getIsFraud())
                .riskScore(aiResponse.getFraudProbability())
                .status(aiResponse.getStatus())
                .build();

        return repository.save(transaction);
    }
}
