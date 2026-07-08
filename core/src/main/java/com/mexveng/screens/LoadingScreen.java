package com.mexveng.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.mexveng.Main;
import com.mexveng.world.GameMap;

public class LoadingScreen  extends AbstractScreen{


    private final AssetManager assetManager;


    public LoadingScreen(Game game) {
        super(game);
        Main main = (Main) game;
        assetManager = main.getAssetManager();
    }

    @Override
    public void render(float delta){
        Gdx.gl.glClearColor(0.8F,0.2F,0.6F,1.0F);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if(assetManager.update()){
            getGame().setScreen(new GameScreen(getGame(), GameMap.CALDARIS, "spawn_default"));
        }

    }

    @Override
    public void show() {
        for (GameMap map : GameMap.values()) {
            ((Main) getGame()).getMapLoader().queue(map);
        }
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void dispose() {

    }
}
