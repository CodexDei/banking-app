package com.codexdei.banking_app.legacy.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.codexdei.banking_app.legacy.model.LegacyBalanceRecord;

public class LegacyBalanceParserTest {

    private final LegacyBalanceParser parser = new LegacyBalanceParser();

    @Test
    void shouldParseValidLegacyBalanceMessage() {

        // Arrange — Preparar
        String message = "0001234567COP000000125075";

        // Act — Ejecutar
        LegacyBalanceRecord result = parser.parse(message);

        // Assert — Verificar
        assertEquals("0001234567", result.accountNumber());
        assertEquals("COP", result.currency());
        assertEquals(
                new BigDecimal("1250.75"), result.availableBalance());

    }

    @Test
    void shouldRejectInvalidMessageLength() {

        String message = "123COP";

        assertThrows(IllegalArgumentException.class, () -> parser.parse(message));
    }

    @Test
    void shouldRejectInvalidBalance() {

        String message = "0001234567COP00000012AB75";

        assertThrows(IllegalArgumentException.class, () -> parser.parse(message));
    }

    @Test
    void shouldRejectUnsupportedCurrency() {

        String message = "0001234567USD000000125075";

        assertThrows(IllegalArgumentException.class, () -> parser.parse(message));
    }

    @Test
    void shouldRejectNullMessage() {

        assertThrows(IllegalArgumentException.class, () -> parser.parse(null));
    }

    @Test
    void shouldRejectInvalidAccountNumber() {

        String message = "ABC1234567COP000000125075";

        assertThrows(IllegalArgumentException.class, () -> parser.parse(message));
    }

    @Test
    void shouldParseZeroBalance() {

        String message = "0001234567COP000000000000";

        LegacyBalanceRecord result = parser.parse(message);

        assertEquals(new BigDecimal("0.00"), result.availableBalance());
    }

}
