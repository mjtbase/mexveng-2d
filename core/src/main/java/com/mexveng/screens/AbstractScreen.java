package com.mexveng.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;

public class AbstractScreen implements Screen {

    private final Game game;

    public AbstractScreen(Game game){
        this.game = game;
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {

    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }

    protected Game getGame(){
        return game;
    }
}
