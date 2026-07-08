package com.mexveng.merchant;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MerchantLoader {

    public static Map<String, MerchantData> load(String jsonPath){
        String jsonContent = Gdx.files.internal(jsonPath).readString();
        JsonValue root = new JsonReader().parse(jsonContent);
        Map<String, MerchantData> merchants = new HashMap<>();

        for(JsonValue entry : root){
            String merchantId = entry.getString("merchantId");
            List<StockEntry> stock = new ArrayList<>();
            JsonValue stockArray = entry.get("stock");

            for(JsonValue stockEntry : stockArray){
                String itemId = stockEntry.getString("itemId");
                int buyPrice = stockEntry.getInt("buyPrice");
                float sellMultiplier = stockEntry.getFloat("sellMultiplier");

                StockEntry newStockEntry = new StockEntry(itemId, buyPrice, sellMultiplier);
                stock.add(newStockEntry);
            }

            MerchantData merchantData = new MerchantData(merchantId, stock);
            merchants.put(merchantId, merchantData);
        }

        return merchants;
    }
}
