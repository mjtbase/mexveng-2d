package com.mexveng.inventory;

import com.mexveng.item.Item;
import com.mexveng.item.ItemCategory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventory {

    private Item weaponSlot;
    private Item armourSlot;
    private Item accessorySlot;
    private final int maxBagCapacity;
    private final List<Item> bag;

    public Inventory(){
        maxBagCapacity = 20;
        bag = new ArrayList<>();
    }

    public boolean addToBag(Item item){
        if(!isBagFull()){
            bag.add(item);
            return true;
        }

        return false;
    }

    public Item removeFromBag(Item item){
        if(isItemInBag(item)){
            bag.remove(item);
            return item;
        }

        return null;
    }

    public boolean isItemInBag(Item item){
        return bag.contains(item);
    }

    public boolean isBagFull(){
        return getCurrentBagCapacity() == maxBagCapacity;
    }

    public int getCurrentBagCapacity(){
        return bag.size();
    }

    public List<Item> getBag(){
        return Collections.unmodifiableList(bag);
    }

    public Item getWeapon(){
        return weaponSlot;
    }

    public Item getArmour(){
        return armourSlot;
    }

    public Item getAccessory(){
        return accessorySlot;
    }

    public void equip(Item item){
        switch(item.getCategory()){
            case QUEST_ITEM, CONSUMABLE, ARTEFACT:
                throw new IllegalArgumentException("Cannot equip item of category: " + item.getCategory());
            case WEAPON:
                if(weaponSlot != null){
                    bag.add(weaponSlot);
                }
                weaponSlot = item;
                break;
            case ARMOUR:
                if(armourSlot != null){
                    bag.add(armourSlot);
                }
                armourSlot = item;
                break;
            case ACCESSORY:
                if(accessorySlot != null){
                    bag.add(accessorySlot);
                }
                accessorySlot = item;
                break;
        }
    }

    public Item unequip(ItemCategory category){
        Item itemRemoved;

        switch(category){
            case WEAPON:
                if(weaponSlot == null){
                    return null;
                }

                itemRemoved = weaponSlot;
                weaponSlot = null;
                bag.add(itemRemoved);

                return itemRemoved;
            case ARMOUR:
                if(armourSlot == null){
                    return null;
                }

                itemRemoved = armourSlot;
                armourSlot = null;
                bag.add(itemRemoved);

                return itemRemoved;
            case ACCESSORY:
                if(accessorySlot == null){
                    return null;
                }

                itemRemoved = accessorySlot;
                accessorySlot = null;
                bag.add(itemRemoved);

                return itemRemoved;
            default:
                return null;
        }
    }
}
