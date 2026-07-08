package com.mexveng.dialogue;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.ObjectMap;

public class DialogueLoader {

    public static ObjectMap<String, DialogueNode> load(String path){
        JsonValue root = new JsonReader().parse(Gdx.files.internal(path));
        ObjectMap<String, DialogueNode> nodes = new ObjectMap<>();
        for(JsonValue nodeJson : root.get("nodes")){
            String id = nodeJson.getString("id");
            String speaker = nodeJson.getString("speaker");
            String text = nodeJson.getString("text");
            Array<DialogueResponse> responses = new Array<>();
            for(JsonValue responseJson : nodeJson.get("responses")){
                String responseText = responseJson.getString("text");
                String next = responseJson.getString("next");
                responses.add(new DialogueResponse(responseText, next));
            }

            DialogueNode node = new DialogueNode(id, speaker, text, responses);
            nodes.put(id, node);
        }

        return nodes;
    }
}
