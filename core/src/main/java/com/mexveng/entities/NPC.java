package com.mexveng.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.mexveng.dialogue.DialogueManager;
import com.mexveng.interaction.Interactable;

public class NPC implements Interactable {

    private static final float WANDER_SPEED = 40.0F;
    private static final float WAIT_DURATION = 2.0F;
    private static final int TILE_SIZE = 32;

    private float x;
    private float y;
    private final float homeX;
    private final float homeY;
    private float targetX;
    private float targetY;
    private final float wanderRadius;
    private final float interactRadius;
    private float waitTimer;
    private final String dialogueFile;

    private final NpcBehaviour npcBehaviour;
    private final DialogueManager dialogueManager;

    private final Rectangle npcHitbox;

    public NPC(float x, float y, NpcBehaviour npcBehaviour, float wanderRadius, float interactRadius, String dialogueFile){
        homeX = x;
        homeY = y;
        targetX = x;
        targetY = y;
        this.x = x;
        this.y = y;
        this.npcBehaviour = npcBehaviour;
        this.wanderRadius = wanderRadius;
        this.interactRadius = interactRadius;
        this.dialogueFile = dialogueFile;
        npcHitbox = new Rectangle(x, y, TILE_SIZE, TILE_SIZE);
        dialogueManager = new DialogueManager();
    }

    public void render(ShapeRenderer shapeRenderer){
        shapeRenderer.setColor(Color.BLUE);
        shapeRenderer.rect(x, y, npcHitbox.width, npcHitbox.height);
    }

    public void update(float deltaTime){
        if(npcBehaviour == NpcBehaviour.STATIC){
            return;
        }else{
            updateWander(deltaTime);
        }
    }

    private void updateWander(float deltaTime){
        if(waitTimer > 0){
            waitTimer -= deltaTime;
            return;
        }
        float dx = targetX - x;
        float dy = targetY - y;
        float distance = (float)Math.sqrt(dx * dx + dy * dy);
        if(distance < 2.0F){
            waitTimer = WAIT_DURATION;
            pickNewTarget();
        }else{
            x += (dx / distance) * WANDER_SPEED * deltaTime;
            y += (dy / distance) * WANDER_SPEED * deltaTime;
            npcHitbox.setPosition(x, y);
        }
    }

    private void pickNewTarget(){
        float angle = MathUtils.random(0, MathUtils.PI2);
        float distance = MathUtils.random(0, wanderRadius * TILE_SIZE);
        targetX = homeX + MathUtils.cos(angle) * distance;
        targetY = homeY + MathUtils.sin(angle) * distance;
    }

    @Override
    public float x(){
        return x;
    }

    @Override
    public float y(){
        return y;
    }

    @Override
    public float interactRadius(){
        return interactRadius;
    }

    @Override
    public void onInteract(){
        Gdx.app.log("NPC", dialogueFile);
        dialogueManager.start(dialogueFile);
    }

    public Rectangle getNpcHitbox(){
        return npcHitbox;
    }

    public String getDialogueFile(){
        return dialogueFile;
    }

    public DialogueManager getDialogueManager(){
        return dialogueManager;
    }
}
