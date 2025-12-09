package com.example.microservices.model;

import java.math.BigDecimal;

public record OrderSummary(Long id, String statut, BigDecimal total) {
}
