package com.stockwave.backend.controllers;

import com.stockwave.backend.dto.BuyRequest;
import com.stockwave.backend.dto.SellRequest;
import com.stockwave.backend.models.Stock;
import com.stockwave.backend.service.StockService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StockController {
    StockService stockService;

    StockController(StockService stockService){
        this.stockService = stockService;
    }
    @GetMapping()
    public ResponseEntity<List<Stock>> stocks() {
        return ResponseEntity.ok(stockService.getAllStocks());
    }

    @PostMapping("/buy")
    public ResponseEntity<String> buy(@RequestBody BuyRequest request) {
        return ResponseEntity.ok(stockService.buyStock(request.getEmail(), request.getSymbol(), request.getShares()));
    }

    @PostMapping("/sell")
    public ResponseEntity<String> sell(@RequestBody SellRequest request) {
        return ResponseEntity.ok(stockService.sellStock(request.getEmail(), request.getSymbol(), request.getShares()));
    }
}
