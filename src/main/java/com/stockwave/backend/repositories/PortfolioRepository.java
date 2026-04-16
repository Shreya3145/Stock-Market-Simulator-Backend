package com.stockwave.backend.repositories;

import com.stockwave.backend.models.Portfolio;
import com.stockwave.backend.models.Stock;
import com.stockwave.backend.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {
    Optional<Portfolio> findPortfolioItemByUserAndStock(User user, Stock stock);
    List<Portfolio> findByUser(User user);
}
