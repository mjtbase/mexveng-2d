package com.mexveng.world;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;

public class MapLoader {

    private final AssetManager assetManager;

    public MapLoader(AssetManager assetManager){
        this.assetManager = assetManager;
        assetManager.setLoader(TiledMap.class, new TmxMapLoader());
    }

    public void queue(GameMap map){
        assetManager.load(map.path, TiledMap.class);
    }

    public TiledMap get(GameMap map){
        return assetManager.get(map.path, TiledMap.class);
    }
}
