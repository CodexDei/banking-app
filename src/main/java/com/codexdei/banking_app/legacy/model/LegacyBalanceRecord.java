package com.codexdei.banking_app.legacy.model;

import java.math.BigDecimal;

public record LegacyBalanceRecord(

                String accountNumber,
                String currency,
                BigDecimal availableBalance) {
}
