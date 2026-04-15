package com.stockwave.backend.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Transaction {

    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @ManyToOne
    @JoinColumn(name = "stock_id")
    Stock stock;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private TransactionType type;

    @Column
    private Integer totalShares;

    @Column(nullable = false)
    private Double priceDuringPurchase;

    @Column(nullable = false)
    private Double totalAmount;

}
