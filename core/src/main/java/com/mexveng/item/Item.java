package com.mexveng.item;

public class Item {

    private final String id;
    private final String name;
    private final String description;
    private final ItemCategory category;
    private final int damage;
    private final int defence;
    private final int value;
    private final String spritePath;

    public Item(String id, String name, String description, ItemCategory category, int damage, int defence, int value, String spritePath){
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.damage = damage;
        this.defence = defence;
        this.value = value;
        this.spritePath = spritePath;
    }

    @Override
    public String toString(){
        return name + " [" + category + "]";
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public ItemCategory getCategory() {
        return category;
    }

    public int getDamage() {
        return damage;
    }

    public int getDefence() {
        return defence;
    }

    public int getValue() {
        return value;
    }

    public String getSpritePath() {
        return spritePath;
    }
}
