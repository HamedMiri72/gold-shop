package com.goldshop.pricing;


import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PricingService {

    private static final BigDecimal VAT_PERCENT = new BigDecimal("20");

    private final GoldPriceSource goldPriceSource;
    private final PriceCalculator priceCalculator;

    public PricingService(GoldPriceSource goldPriceSource, PriceCalculator priceCalculator) {
        this.goldPriceSource = goldPriceSource;
        this.priceCalculator = priceCalculator;

    }

    public BigDecimal quote(BigDecimal weight, Purity purity,
                            BigDecimal buildPercent, BigDecimal profitPercent){

        BigDecimal pricePerGram = goldPriceSource.pricePerGram();
        BigDecimal totalPrice = priceCalculator.finalPrice(weight,pricePerGram, purity,
                buildPercent, profitPercent, VAT_PERCENT);
        return totalPrice;

    }
}