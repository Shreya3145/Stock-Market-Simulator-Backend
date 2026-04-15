package com.stockwave.backend.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Portfolio {

    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @ManyToOne
    @JoinColumn(name = "stock_id")
    Stock stock;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private int sharesOwned;




}
