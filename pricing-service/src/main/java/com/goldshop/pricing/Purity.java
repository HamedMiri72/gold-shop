package com.goldshop.pricing;

import java.math.BigDecimal;

public enum Purity {


    CARAT_9(new BigDecimal("0.375")),
    CARAT_14(new BigDecimal("0.585")),
    CARAT_18(new BigDecimal("0.750")),
    CARAT_22(new BigDecimal("0.916"));

    private final BigDecimal share;

    Purity(BigDecimal share){
        this.share = share;
    }

    public BigDecimal share(){
        return share;
    }


}
