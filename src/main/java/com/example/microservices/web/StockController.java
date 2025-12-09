package com.example.microservices.web;

import com.example.microservices.model.StockItem;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/stock")
public class StockController {

    @GetMapping
    public List<StockItem> consulterStock() {
        return List.of(
                new StockItem("A100", 12),
                new StockItem("B200", 5),
                new StockItem("C300", 0)
        );
    }
}
