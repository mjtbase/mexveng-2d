package com.mexveng.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.mexveng.inventory.Inventory;

public class InventoryUI {

    private final Inventory inventory;
    private final BitmapFont font;
    private boolean visible;

    public InventoryUI(Inventory inventory){
        this.inventory = inventory;
        this.font = new BitmapFont();
        visible = false;
    }

    public void toggle(){
        visible = !visible;
    }

    public boolean isVisible(){
        return visible;
    }

    public void render(SpriteBatch spriteBatch, ShapeRenderer shapeRenderer, int screenWidth, int screenHeight){

        if(!isVisible()){
            return;
        }

        float panelX = 40.0F;
        float panelY = screenHeight - 300.0F;
        float slotSize = 64.0F;
        float gap = 16.0F;
        float slotStep = slotSize + gap;

        int columns = 4;
        int rows = 5;
        float cellSize = 64.0F;
        float cellGap = 8.0F;
        float gridX = panelX + slotSize + (gap * 2);
        float gridY = panelY;

        renderEquipmentPanel(spriteBatch, shapeRenderer, panelX, panelY, slotSize, slotStep);
        int hoveredIndex = findHoveredBagIndex(screenHeight, columns, rows, gridX, gridY, cellSize, cellGap);
        renderBagHoverHighlight(shapeRenderer, hoveredIndex, columns, gridX, gridY, cellSize, cellGap);
        renderBagGrid(spriteBatch, shapeRenderer, columns, rows, gridX, gridY, cellSize, cellGap);
    }

    private void renderEquipmentPanel(SpriteBatch spriteBatch, ShapeRenderer shapeRenderer, float panelX, float panelY, float slotSize, float slotStep){
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.rect(panelX, panelY, slotSize, slotSize);
        shapeRenderer.rect(panelX, panelY - slotStep, slotSize, slotSize);
        shapeRenderer.rect(panelX, panelY - (slotStep * 2), slotSize, slotSize);
        shapeRenderer.end();

        spriteBatch.begin();
        font.draw(spriteBatch, "WEAPON", panelX, panelY + slotSize + 4.0F);
        font.draw(spriteBatch, "ARMOUR", panelX, panelY - slotStep + slotSize + 4.0F);
        font.draw(spriteBatch, "ACCESSORY", panelX, panelY - (slotStep * 2) + slotSize + 4.0F);
        if(inventory.getWeapon() != null){
            font.draw(spriteBatch, inventory.getWeapon().getName(), panelX + 4.0F, panelY + slotSize - 4.0F);
        }

        if(inventory.getArmour() != null){
            font.draw(spriteBatch, inventory.getArmour().getName(), panelX + 4.0F, panelY - slotStep + slotSize - 4.0F);
        }

        if(inventory.getAccessory() != null){
            font.draw(spriteBatch, inventory.getAccessory().getName(), panelX + 4.0F, panelY - (slotStep * 2) + slotSize - 4.0F);
        }
        spriteBatch.end();
    }

    private int findHoveredBagIndex(int screenHeight, int columns, int rows, float gridX, float gridY, float cellSize, float cellGap){
        int mouseX = Gdx.input.getX();
        int mouseY = screenHeight - Gdx.input.getY();
        int hoveredIndex = -1;

        for(int row = 0; row < rows; row++){
            for(int col = 0; col < columns; col++){
                float cellX = gridX + col * (cellSize + cellGap);
                float cellY = gridY - row * (cellSize + cellGap);
                if(mouseX >= cellX && mouseX <= cellX + cellSize && mouseY >= cellY && mouseY <= cellY + cellSize){
                    hoveredIndex = row * columns + col;
                }
            }
        }

        return hoveredIndex;
    }

    private void renderBagHoverHighlight(ShapeRenderer shapeRenderer, int hoveredIndex, int columns, float gridX, float gridY, float cellSize, float cellGap){
        if(hoveredIndex == -1){
            return;
        }

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0.4F, 0.4F, 0.1F, 1.0F);
        int hoverRow = hoveredIndex / columns;
        int hoverCol = hoveredIndex % columns;
        float hoverX = gridX + hoverCol * (cellSize + cellGap);
        float hoverY = gridY - hoverRow * (cellSize + cellGap);
        shapeRenderer.rect(hoverX, hoverY, cellSize, cellSize);
        shapeRenderer.end();
    }

    private void renderBagGrid(SpriteBatch spriteBatch, ShapeRenderer shapeRenderer, int columns, int rows, float gridX, float gridY, float cellSize, float cellGap){
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        for(int row = 0; row < rows; row++){
            for(int col = 0; col < columns; col++){
                float cellX = gridX + col * (cellSize + cellGap);
                float cellY = gridY - row * (cellSize + cellGap);
                shapeRenderer.rect(cellX, cellY, cellSize, cellSize);
            }
        }
        shapeRenderer.end();

        spriteBatch.begin();
        for(int index = 0; index < rows * columns; index++){
            if(index < inventory.getBag().size()){
                int row = index / columns;
                int col = index % columns;
                float cellX = gridX + col * (cellSize + cellGap);
                float cellY = gridY - row * (cellSize + cellGap);
                font.draw(spriteBatch, inventory.getBag().get(index).getName(), cellX + 4.0F, cellY + cellSize - 4.0F);
            }
        }
        spriteBatch.end();
    }

    public void dispose(){
        font.dispose();
    }
}
