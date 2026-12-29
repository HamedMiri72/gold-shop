package com.goldshop.pricing;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class FixedGoldPriceSource implements GoldPriceSource{

    private static final BigDecimal PRICE_PER_GRAM = new BigDecimal("100.00");
    @Override
    public BigDecimal pricePerGram() {
        return PRICE_PER_GRAM;
    }
}
