package com.finance.transaction_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WalletUpdateEvent {
    private Long walletId;
    private BigDecimal amount; // to be deducted
}
