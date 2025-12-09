package com.example.microservices.model;

import java.math.BigDecimal;

public record ConversionResult(BigDecimal montant, BigDecimal taux, BigDecimal montantConverti, String description) {
}
