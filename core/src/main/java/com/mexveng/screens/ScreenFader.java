package com.mexveng.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;

public class ScreenFader {

    private static final float DURATION = 0.15F;

    private State state;
    private float alpha;

    public ScreenFader(){
        state = State.IDLE;
    }

    private enum State{
        IDLE, FADING_OUT, BLACK, FADING_IN
    }

    public void update(float deltaTime){
        if(state == State.FADING_OUT){
            alpha += deltaTime / DURATION;
            if(alpha >= 1.0F){
                alpha = 1.0F;
                state = State.BLACK;
            }
        }

        if(state == State.FADING_IN){
            alpha -= deltaTime / DURATION;
            if(alpha <= 0.0F){
                state = State.IDLE;
                alpha = 0.0F;
            }
        }
    }

    public void render(ShapeRenderer shapeRenderer, Matrix4 projection){
        if(alpha <= 0.0F){
            return;
        }

        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        shapeRenderer.setProjectionMatrix(projection);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0.0F,0.0F,0.0F,alpha);
        shapeRenderer.rect(0,0,Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        shapeRenderer.end();
        Gdx.gl.glDisable(GL20.GL_BLEND);
    }

    public void startFadeOut(){
        if(state == State.IDLE){
            state = State.FADING_OUT;
            alpha = 0.0F;
        }
    }

    public void startFadeIn(){
        state = State.FADING_IN;
    }

    public boolean isBlack(){
        return state == State.BLACK;
    }

    public boolean isFading(){
        return state != State.IDLE;
    }




}
