package com.mexveng;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.assets.AssetManager;
import com.mexveng.item.Item;
import com.mexveng.item.ItemLoader;
import com.mexveng.screens.LoadingScreen;
import com.mexveng.world.MapLoader;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game {

    private final AssetManager assetManager = new AssetManager();
    private final MapLoader mapLoader = new MapLoader(assetManager);
    private List<Item> itemRegistry;

    @Override
    public void create() {
        itemRegistry = ItemLoader.load("data/items/items.json");
        LoadingScreen loadingScreen = new LoadingScreen(this);
        setScreen(loadingScreen);
    }

    @Override
    public void dispose() {
        assetManager.dispose();
    }

    public AssetManager getAssetManager(){
        return assetManager;
    }

    public MapLoader getMapLoader(){
        return mapLoader;
    }

    public Item getItemById(String id){
        for(Item item : itemRegistry){
            if(Objects.equals(item.getId(), id)){
                return item;
            }
        }

        return null;
    }

    public List<Item> getItemRegistry(){
        return Collections.unmodifiableList(itemRegistry);
    }
}
