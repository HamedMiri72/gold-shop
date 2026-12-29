package com.goldshop.pricing;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;


@Component
public class PriceCalculator {



    public BigDecimal goldValue(BigDecimal weight, BigDecimal pureGoldPrice, Purity purity){

        BigDecimal total = weight.multiply(pureGoldPrice).multiply(purity.share());
        return total;

    }


    private BigDecimal addPercent(BigDecimal amount, BigDecimal percent){

        BigDecimal multiplier = percent.movePointLeft(2).add(BigDecimal.ONE);
        return multiplier.multiply(amount);
    }

    public BigDecimal finalPrice(BigDecimal weight, BigDecimal pureGoldPrice,Purity purity,
                                 BigDecimal buildPercent,BigDecimal profitPercent,BigDecimal vatPercent){

        BigDecimal goldValue = goldValue(weight, pureGoldPrice, purity);
        BigDecimal withBuild = addPercent(goldValue, buildPercent);
        BigDecimal withProfit = addPercent(withBuild, profitPercent);
        BigDecimal withVat = addPercent(withProfit, vatPercent);

        return withVat.setScale(2, RoundingMode.HALF_UP);

    }


}
