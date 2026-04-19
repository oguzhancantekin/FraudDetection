package com.oguzhan.fraud.dto;

import lombok.Data;
import java.util.List;

@Data
public class TransactionRequest {
    private String transactionId;
    private Double amount;
    private List<Double> vFeatures; // V1-V28
}
