package com.mexveng.item;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;

import java.util.ArrayList;
import java.util.List;

public class ItemLoader {

    public static List<Item> load(String jsonPath){
        String jsonContent = Gdx.files.internal(jsonPath).readString();
        JsonValue root = new JsonReader().parse(jsonContent);
        List<Item> items = new ArrayList<>();

        for(JsonValue entry : root){
            String spritePath = entry.getString("spritePath");
            String id = entry.getString("id");
            String name = entry.getString("name");
            String description = entry.getString("description");
            ItemCategory category = ItemCategory.valueOf(entry.getString("category"));
            int damage = entry.getInt("damage");
            int defence = entry.getInt("defence");
            int value = entry.getInt("value");

            Item item = new Item(id, name, description, category, damage, defence, value, spritePath);
            items.add(item);
        }

        return items;
    }
}
