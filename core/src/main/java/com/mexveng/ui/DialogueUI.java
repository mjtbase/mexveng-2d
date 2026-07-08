package com.mexveng.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.mexveng.dialogue.DialogueNode;
import com.mexveng.dialogue.DialogueResponse;
import com.mexveng.input.InputHandler;

public class DialogueUI {

    private static final float BOX_PADDING = 16.0F;

    private final BitmapFont font = new BitmapFont();
    private int selectedIndex = 0;

    public int update(DialogueNode node, InputHandler inputHandler){
        int count = node.responses.size;
        if(count == 0 && inputHandler.isConfirmPressed()){
            return 0;
        }

        if(inputHandler.isArrowUpPressed()){
            selectedIndex--;
            if(selectedIndex < 0){
                selectedIndex = 0;
            }
        }

        if(inputHandler.isArrowDownPressed()){
            selectedIndex++;
            if(selectedIndex > count -1){
                selectedIndex = count - 1;
            }
        }

        if(inputHandler.isKey1Pressed() && count >= 1){
            return 0;
        }

        if(inputHandler.isKey2Pressed() && count >= 2){
            return 1;
        }

        if(inputHandler.isKey3Pressed() && count >= 3){
            return 2;
        }

        if(inputHandler.isConfirmPressed() && count > 0){
            return selectedIndex;
        }

        return -1;
    }

    public void render(DialogueNode node, SpriteBatch spriteBatch, ShapeRenderer shapeRenderer, int screenWidth, int screenHeight){
        float boxWidth = screenWidth * 0.8F;
        float boxHeight = screenHeight * 0.3F;
        float boxX = (screenWidth - boxWidth) / 2.0F;
        float boxY = BOX_PADDING;
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(new Color(0.1F,0.1F,0.1F,0.9F));
        shapeRenderer.rect(boxX, boxY,boxWidth,boxHeight);
        shapeRenderer.end();

        spriteBatch.begin();
        font.draw(spriteBatch,node.speaker, boxX + BOX_PADDING, boxY + boxHeight - BOX_PADDING);
        font.draw(spriteBatch, node.text, boxX + BOX_PADDING, boxY + boxHeight - BOX_PADDING - 24.0F);

        int index = 0;
        for(DialogueResponse response : node.responses){
            float responseY = boxY + boxHeight - BOX_PADDING - 60.0F - (index * 20.0F);
            if(index == selectedIndex){
                font.setColor(Color.YELLOW);
            }else{
                font.setColor(Color.WHITE);
            }
            font.draw(spriteBatch, (index + 1) + ". " + response.text, boxX + BOX_PADDING, responseY);
            index++;
        }

        font.setColor(Color.WHITE);
        spriteBatch.end();
    }

    public void updateMouseHover(DialogueNode node, int screenWidth, int screenHeight){
        int count = node.responses.size;
        if(count == 0){
            return;
        }

        float boxWidth = screenWidth * 0.8F;
        float boxHeight = screenHeight * 0.3F;
        float boxX = (screenWidth - boxWidth) / 2.0F;
        float boxY = BOX_PADDING;
        int mouseX = Gdx.input.getX();
        int mouseY = screenHeight - Gdx.input.getY();
        int index = 0;
        for(DialogueResponse response : node.responses){
            float responseY = boxY + boxHeight - BOX_PADDING - 60.0F - (index * 20.0F);
            if(mouseX >= boxX && mouseX <= boxX + boxWidth && mouseY >= responseY - 16.0F && mouseY <= responseY){
                selectedIndex = index;
            }
            index++;
        }
    }

    public void reset(){
        selectedIndex = 0;
    }

    public void dispose(){
        font.dispose();
    }

}
