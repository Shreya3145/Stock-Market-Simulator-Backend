package com.stockwave.backend.repositories;

import com.stockwave.backend.models.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, Long> {
    Optional<Stock>  findStockBySymbol(String symbol);

}
