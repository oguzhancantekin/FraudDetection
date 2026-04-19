package com.oguzhan.fraud.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class AiPredictionResponse {
    @JsonProperty("is_fraud")
    private Boolean isFraud;
    
    @JsonProperty("fraud_probability")
    private Double fraudProbability;
    
    private String status;
}
