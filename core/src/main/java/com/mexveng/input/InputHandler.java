package com.mexveng.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class InputHandler {

    private float dx;
    private float dy;
    private boolean interactPressed;
    private boolean confirmPressed;
    private boolean arrowUpPressed;
    private boolean arrowDownPressed;
    private boolean key1Pressed;
    private boolean key2Pressed;
    private boolean key3Pressed;
    private boolean inventoryKeyPressed;

    public void update(){
        dx = 0.0F;
        dy = 0.0F;
        interactPressed = false;

        checkKeysPressed();

        float length = (float) Math.sqrt(dx * dx + dy * dy);
        if(length > 0.0F){
            dx /= length;
            dy /= length;
        }
    }

    private void checkKeysPressed(){
        if(keyPressedA()){
            dx = -1.0F;
        }

        if(keyPressedD()){
            dx = 1.0F;
        }

        if(keyPressedE()){
            interactPressed = true;
        }

        if(keyPressedW()){
            dy = 1;
        }

        if(keyPressedS()){
            dy = -1;
        }

        confirmPressed = keyPressedSpace();
        arrowUpPressed = keyPressedUp();
        arrowDownPressed = keyPressedDown();
        key1Pressed = keyPressed1();
        key2Pressed = keyPressed2();
        key3Pressed = keyPressed3();
        inventoryKeyPressed = keyPressedTab();
    }

    private boolean keyPressed1(){
        return Gdx.input.isKeyJustPressed(Input.Keys.NUM_1);
    }

    private boolean keyPressed2(){
        return Gdx.input.isKeyJustPressed(Input.Keys.NUM_2);
    }

    private boolean keyPressed3(){
        return Gdx.input.isKeyJustPressed(Input.Keys.NUM_3);
    }

    private boolean keyPressedA(){
        return Gdx.input.isKeyPressed(Input.Keys.A);
    }

    private boolean keyPressedD(){
        return Gdx.input.isKeyPressed(Input.Keys.D);
    }

    private boolean keyPressedE(){
        return Gdx.input.isKeyJustPressed(Input.Keys.E);
    }

    private boolean keyPressedW(){
        return Gdx.input.isKeyPressed(Input.Keys.W);
    }

    private boolean keyPressedS(){
        return Gdx.input.isKeyPressed(Input.Keys.S);
    }

    private boolean keyPressedSpace(){
        return Gdx.input.isKeyJustPressed(Input.Keys.SPACE);
    }

    private boolean keyPressedTab(){
        return Gdx.input.isKeyJustPressed(Input.Keys.TAB);
    }

    public boolean escKeyPressed(){
        return Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE);
    }

    private boolean keyPressedUp(){
        return Gdx.input.isKeyJustPressed(Input.Keys.UP);
    }

    private boolean keyPressedDown(){
        return Gdx.input.isKeyJustPressed(Input.Keys.DOWN);
    }

    public boolean isInteractPressed(){
        return interactPressed;
    }

    public float dx(){
        return dx;
    }

    public float dy(){
        return dy;
    }

    public boolean isConfirmPressed(){
        return confirmPressed;
    }

    public boolean isArrowUpPressed(){
        return arrowUpPressed;
    }

    public boolean isArrowDownPressed(){
        return arrowDownPressed;
    }

    public boolean isKey1Pressed(){
        return key1Pressed;
    }

    public boolean isKey2Pressed(){
        return key2Pressed;
    }

    public boolean isKey3Pressed(){
        return key3Pressed;
    }

    public boolean isInventoryKeyPressed(){
        return inventoryKeyPressed;
    }


}
