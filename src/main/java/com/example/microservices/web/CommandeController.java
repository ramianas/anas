package com.example.microservices.web;

import com.example.microservices.model.OrderSummary;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/commandes")
public class CommandeController {

    private final List<OrderSummary> commandes = List.of(
            new OrderSummary(1L, "EN_PREPARATION", new BigDecimal("199.90")),
            new OrderSummary(2L, "EXPEDIEE", new BigDecimal("49.00"))
    );

    @GetMapping
    public List<OrderSummary> listerCommandes() {
        return commandes;
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderSummary> recupererCommande(@PathVariable Long id) {
        Optional<OrderSummary> commande = commandes.stream()
                .filter(c -> c.id().equals(id))
                .findFirst();
        return commande.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
