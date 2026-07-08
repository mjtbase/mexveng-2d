package com.mexveng.world;

public enum GameMap {
    CALDARIS("maps/caldaris.tmx"),
    TEST_INTERIOR("maps/test-interior.tmx");

    public final String path;

    GameMap(String path){
        this.path = path;
    }

    public static GameMap fromPath(String path){
        for(GameMap map : GameMap.values()){
            if(map.path.equals(path)){
                return map;
            }
        }
        throw new IllegalArgumentException("No GameMap for path: " + path);
    }
}
