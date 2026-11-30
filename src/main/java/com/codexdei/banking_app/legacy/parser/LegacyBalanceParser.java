package com.codexdei.banking_app.legacy.parser;

import java.math.BigDecimal;

import com.codexdei.banking_app.legacy.model.LegacyBalanceRecord;

public class LegacyBalanceParser {

    public LegacyBalanceRecord parse(String message) {

        if (message == null || message.length() != 25) {

            throw new IllegalArgumentException(
                    "Invalid legacy message length");
        }

        String accountNumber = message.substring(0, 10);
        String currency = message.substring(10, 13);
        String balanceRaw = message.substring(13, 25);

        if (!accountNumber.matches("[0-9]{10}")) {

            throw new IllegalArgumentException(
                    "Invalid account number format");

        }

        if (!currency.equals("COP")) {

            throw new IllegalArgumentException(
                    "Unsupported currency");
        }

        if (!balanceRaw.matches("[0-9]{12}")) {

            throw new IllegalArgumentException(
                    "Invalid balance format");
        }

        BigDecimal availableBalance = new BigDecimal(balanceRaw).movePointLeft(2);

        return new LegacyBalanceRecord(accountNumber, currency, availableBalance);

    }

}
