package com.mexveng.screens;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class Overlay {

    private boolean isVisible = false;

    public abstract void render(SpriteBatch spriteBatch);

    public void setVisible(){
        isVisible = true;
    }

    public void setInvisible(){
        isVisible = false;
    }

    public boolean isVisible(){
        return isVisible;
    }
}
