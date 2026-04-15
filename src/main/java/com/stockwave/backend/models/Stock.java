package com.stockwave.backend.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String stockName;

    @Column(nullable = false, unique = true)
    private String symbol;

    @Column
    private Double price;
}
