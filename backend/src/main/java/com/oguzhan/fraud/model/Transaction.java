package com.oguzhan.fraud.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionId;
    private Double amount;
    private LocalDateTime timestamp;
    
    // Prediction results
    private Boolean isFraud;
    private Double riskScore;
    private String status; // APPROVED, DECLINED, PENDING

    @ElementCollection
    private java.util.List<Double> vFeatures;
}
