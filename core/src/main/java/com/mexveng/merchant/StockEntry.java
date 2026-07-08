package com.mexveng.merchant;

public class StockEntry {

    private final String itemId;
    private final int buyPrice;
    private final float sellMultiplier;

    public StockEntry(String itemId, int buyPrice, float sellMultiplier){
        this.itemId = itemId;
        this.buyPrice = buyPrice;
        this.sellMultiplier = sellMultiplier;
    }

    public String getItemId() {
        return itemId;
    }

    public int getBuyPrice() {
        return buyPrice;
    }

    public float getSellMultiplier() {
        return sellMultiplier;
    }
}
