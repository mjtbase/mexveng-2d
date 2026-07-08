package com.mexveng.dialogue;

import com.badlogic.gdx.utils.ObjectMap;

public class DialogueManager {

    private ObjectMap<String, DialogueNode> nodes;
    private DialogueNode currentNode;
    private boolean active;

    public void start(String dialogueFile){
        nodes = DialogueLoader.load(dialogueFile);
        currentNode = nodes.get("start");
        active = true;
    }

    public void advance(int responseIndex){
        if(!active){
            return;
        }

        if(currentNode.responses.isEmpty()){
            end();
            return;
        }

        DialogueResponse selected = currentNode.responses.get(responseIndex);
        DialogueNode next = nodes.get(selected.next);
        if(next == null){
            end();
            return;
        }

        currentNode = next;
    }

    private void end(){
        active = false;
        currentNode = null;
        nodes = null;
    }

    public boolean isActive(){
        return active;
    }

    public DialogueNode getCurrentNode(){
        return currentNode;
    }

    public void cancel(){
        end();
    }
}
