package com.example.microservices.web;

import com.example.microservices.model.ConversionResult;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;

@RestController
@RequestMapping("/conversion")
public class ConversionController {

    @GetMapping
    public ConversionResult convertir(@RequestParam(name = "montant") double montant,
                                      @RequestParam(name = "taux") double taux) {
        if (taux <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le taux doit être positif");
        }

        BigDecimal montantDecimal = BigDecimal.valueOf(montant);
        BigDecimal tauxDecimal = BigDecimal.valueOf(taux);
        BigDecimal resultat = montantDecimal.multiply(tauxDecimal).setScale(2, RoundingMode.HALF_UP);

        return new ConversionResult(montantDecimal, tauxDecimal, resultat, "Conversion monétaire simulée");
    }
}
