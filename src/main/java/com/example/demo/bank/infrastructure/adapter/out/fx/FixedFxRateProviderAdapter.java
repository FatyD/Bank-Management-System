package com.example.demo.bank.infrastructure.adapter.out.fx;

import com.example.demo.bank.domain.model.CurrencyCode;
import com.example.demo.bank.domain.ports.out.FxRateProviderPort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class FixedFxRateProviderAdapter implements FxRateProviderPort {

    @Override
    public BigDecimal getRate(CurrencyCode from, CurrencyCode to) {
        if (from == to) {
            return BigDecimal.ONE;
        }
        // Very simple fixed demo rates
        if (from == CurrencyCode.EUR && to == CurrencyCode.USD) {
            return BigDecimal.valueOf(1.10);
        }
        if (from == CurrencyCode.USD && to == CurrencyCode.EUR) {
            return BigDecimal.valueOf(0.90);
        }
        if (from == CurrencyCode.EUR && to == CurrencyCode.GBP) {
            return BigDecimal.valueOf(0.85);
        }
        if (from == CurrencyCode.GBP && to == CurrencyCode.EUR) {
            return BigDecimal.valueOf(1.15);
        }
        // Fallback generic rate
        return BigDecimal.ONE.setScale(2, RoundingMode.HALF_UP);
    }
}

