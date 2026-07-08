package com.mexveng.dialogue;

import com.badlogic.gdx.utils.Array;

public class DialogueNode {

    public final String id;
    public final String speaker;
    public final String text;
    public final Array<DialogueResponse> responses;

    public DialogueNode(String id, String speaker, String text, Array<DialogueResponse> responses){
        this.id = id;
        this.speaker = speaker;
        this.text = text;
        this.responses = responses;
    }
}
