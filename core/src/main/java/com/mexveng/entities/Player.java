package com.mexveng.entities;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.mexveng.input.InputHandler;
import com.mexveng.inventory.Inventory;

public class Player {

    private final InputHandler inputHandler;
    private final Inventory inventory;
    private int coins;

    private float dx;
    private float x;
    private float dy;
    private float y;
    private float speed;

    private final Rectangle playerHitbox;

    public Player(){
        speed = 125.0F;
        playerHitbox = new Rectangle(x, y, 32.0F, 32.0F);
        inputHandler = new InputHandler();
        this.inventory = new Inventory();
        this.coins = 12;
    }

    public void update(float deltaTime, Array<Rectangle> collisionRects){
        handleInput();
        x += dx * speed * deltaTime;
        y += dy * speed * deltaTime;
        playerHitbox.setPosition(x, y);
        checkCollision(collisionRects, deltaTime);
    }

    public void render(ShapeRenderer shapeRenderer){
        shapeRenderer.setColor(Color.RED);
        shapeRenderer.rect(x, y, playerHitbox.width, playerHitbox.height);
    }

    public float x(){
        return x;
    }

    public float y(){
        return y;
    }

    public void setPosition(float x, float y){
        this.x = x;
        this.y = y;
        playerHitbox.setPosition(x, y);
    }

    public Rectangle getPlayerHitbox(){
        return playerHitbox;
    }

    private void checkCollision(Array<Rectangle> collisionRects, float deltaTime){
        for(Rectangle rectangle : collisionRects){
            if(playerHitbox.overlaps(rectangle)){
                x -= dx * speed * deltaTime;
                y -= dy * speed * deltaTime;
            }
        }
    }

    private void handleInput(){
        dx = inputHandler.dx();
        dy = inputHandler.dy();
    }

    public InputHandler getInputHandler(){
        return inputHandler;
    }

    public void updateInput(){
        inputHandler.update();
    }

    public Inventory getInventory(){
        return inventory;
    }

    public void addCoins(int amount){
        this.coins += amount;
    }

    public boolean spendCoins(int amount){
        if(hasEnoughCoins(amount)){
            this.coins -= amount;
            return true;
        }
        return false;
    }

    private boolean hasEnoughCoins(int amount){
        return this.coins - amount >= 0;
    }

    public int getCoins(){
        return coins;
    }
}
