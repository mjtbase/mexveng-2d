package com.mexveng.interaction;

import com.badlogic.gdx.utils.Array;

public class InteractionSystem {

    private static final float INTERACTION_RADIUS = 48.0F;

    private Interactable active;
    private final Array<Interactable> interactables = new Array<>();

    public void register(Interactable interactable){
        interactables.add(interactable);
    }

    public void update(float playerX, float playerY){
        active = null;
        for(Interactable interactable : interactables){
            float dx = interactable.x() - playerX;
            float dy = interactable.y() - playerY;
            float distance = (float) Math.sqrt(dx * dx + dy * dy);
            if(distance < interactable.interactRadius()){
                active = interactable;
                break;
            }
        }
    }

    public Interactable getActive(){
        return active;
    }

    public void clear(){
        active = null;
        interactables.clear();
    }

}
