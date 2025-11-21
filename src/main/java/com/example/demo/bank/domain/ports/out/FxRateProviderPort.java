package com.example.demo.bank.domain.ports.out;

import com.example.demo.bank.domain.model.CurrencyCode;

import java.math.BigDecimal;

public interface FxRateProviderPort {

    BigDecimal getRate(CurrencyCode from, CurrencyCode to);
}

