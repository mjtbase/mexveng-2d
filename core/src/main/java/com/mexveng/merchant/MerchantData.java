package com.mexveng.merchant;

import java.util.List;

public class MerchantData {

    private final String merchantId;
    private final List<StockEntry> stock;

    public MerchantData(String merchantId, List<StockEntry> stock){
        this.merchantId = merchantId;
        this.stock = stock;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public List<StockEntry> getStock() {
        return stock;
    }
}
