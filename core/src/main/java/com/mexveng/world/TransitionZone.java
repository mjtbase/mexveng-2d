package com.mexveng.world;

import com.badlogic.gdx.math.Rectangle;

public class TransitionZone {

    private final Rectangle rect;
    private final GameMap targetMap;
    private final String spawnPoint;

    public TransitionZone(Rectangle rect, GameMap targetMap, String spawnPoint){
        this.rect = rect;
        this.targetMap = targetMap;
        this.spawnPoint = spawnPoint;
    }

    public Rectangle getRect(){
        return rect;
    }

    public GameMap getTargetMap(){
        return targetMap;
    }

    public String getSpawnPoint(){
        return spawnPoint;
    }
}
