package com.stockwave.backend.dto;

import lombok.Data;

@Data
public class BuyRequest {
    private String email;
    private String symbol;
    private int shares;
}
