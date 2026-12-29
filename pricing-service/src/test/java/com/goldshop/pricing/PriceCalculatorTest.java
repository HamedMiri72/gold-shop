package com.goldshop.pricing;


import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PriceCalculatorTest {


    @Test
    void calculatesFinalPriceForEighteenCaratRing(){


        PriceCalculator priceCalculator = new PriceCalculator();

        BigDecimal result = priceCalculator.finalPrice(new BigDecimal("1.00"), new BigDecimal("100.00"), Purity.CARAT_18,
                new BigDecimal("10.00"), new BigDecimal("7.00"), new BigDecimal("20.00"));

        assertEquals(new BigDecimal("105.93"), result);

    }

}
