package com.mexveng.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.PointMapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileSet;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import com.mexveng.Main;
import com.mexveng.dialogue.DialogueManager;
import com.mexveng.dialogue.DialogueNode;
import com.mexveng.entities.NPC;
import com.mexveng.entities.NpcBehaviour;
import com.mexveng.entities.Player;
import com.mexveng.interaction.Interactable;
import com.mexveng.interaction.InteractionSystem;
import com.mexveng.ui.DialogueUI;
import com.mexveng.ui.InventoryUI;
import com.mexveng.world.GameMap;
import com.mexveng.world.TransitionZone;

public class GameScreen extends AbstractScreen{

    private final PauseOverlay pauseOverlay;
    private final SettingsOverlay settingsOverlay;
    private Player player;
    private Array<NPC> npcs;
    private final InteractionSystem interactionSystem;
    private DialogueManager activeDialogue;
    private final DialogueUI dialogueUI;
    private Array<TransitionZone> transitionZones;
    private final ScreenFader screenFader;
    private InventoryUI inventoryUI;

    private OrthographicCamera camera;
    private ScreenViewport viewport;
    private OrthogonalTiledMapRenderer mapRenderer;
    private Array<Rectangle> collisionRects;
    private SpriteBatch hudBatch;
    private OrthographicCamera hudCamera;
    private ShapeRenderer shapeRenderer;
    private GameMap currentMap;
    private GameMap pendingMap;
    private BitmapFont hudFont;

    private final String spawnPoint;
    private String pendingSpawn;
    private boolean transitioning;
    private boolean mapSwapped;

    private int mapPixelWidth;
    private int mapPixelHeight;

    public GameScreen(Game game, GameMap gameMap, String spawnPoint) {
        super(game);
        this.transitioning = false;
        this.mapSwapped = false;
        currentMap = gameMap;
        this.spawnPoint = spawnPoint;
        pauseOverlay = new PauseOverlay();
        settingsOverlay = new SettingsOverlay();
        interactionSystem = new InteractionSystem();
        activeDialogue = null;
        dialogueUI = new DialogueUI();
        screenFader = new ScreenFader();
    }

    @Override
    public void render(float deltaTime) {
        player.updateInput();
        handleOverlays();
        Gdx.gl.glClearColor(0.2F,0.2F,0.5F,1.0F);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        if(!isGamePaused()){
            if((activeDialogue == null || !activeDialogue.isActive())){
                if(!transitioning){
                    player.update(deltaTime, collisionRects);
                }
            }
            for(NPC npc : npcs){
                npc.update(deltaTime);
            }
            checkTransitionZones();
            updateTransition(deltaTime);
            updateInteractions();
            handleInteraction();
            updateDialogue();
        }
        updateCamera();
        renderWorld();
        renderHud();
    }

    @Override
    public void show() {
        TiledMap map = ((Main) getGame()).getMapLoader().get(currentMap);
        setupCamera();
        setupMap(map);
        player = new Player();
        inventoryUI = new InventoryUI(player.getInventory());
        setupEntities(map, spawnPoint);
        setupHud();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, false);
    }

    @Override
    public void dispose() {
        hudBatch.dispose();
        shapeRenderer.dispose();
        dialogueUI.dispose();
        inventoryUI.dispose();
        hudFont.dispose();
    }

    private void setupCamera(){
        camera = new OrthographicCamera();
        viewport = new ScreenViewport(camera);
        camera.position.set(160,160,0);
        camera.zoom = 0.80F;
        camera.update();
    }

    private void setupMap(TiledMap map){
        int mapTileWidth = map.getProperties().get("width", Integer.class);
        int mapTileHeight = map.getProperties().get("height", Integer.class);
        int tilePixelWidth = map.getProperties().get("tilewidth", Integer.class);
        int tilePixelHeight = map.getProperties().get("tileheight", Integer.class);
        mapPixelWidth = mapTileWidth * tilePixelWidth;
        mapPixelHeight = mapTileHeight * tilePixelHeight;
        for (TiledMapTileSet tileSet : map.getTileSets()) {
            for (TiledMapTile tile : tileSet) {
                tile.getTextureRegion().getTexture().setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
            }
        }
        mapRenderer = new OrthogonalTiledMapRenderer(map, new SpriteBatch());
    }

    private void setupEntities(TiledMap map, String spawnPoint){

        MapObjects entityObjects = map.getLayers().get("entities").getObjects();
        PointMapObject spawnPointObj;
        spawnPointObj = (PointMapObject) entityObjects.get(spawnPoint);
        player.setPosition(spawnPointObj.getPoint().x, spawnPointObj.getPoint().y);
        collisionRects = new Array<>();
        MapObjects mapObjects = map.getLayers().get("collision").getObjects();
        for(RectangleMapObject rectangleObject : mapObjects.getByType(RectangleMapObject.class)){
            collisionRects.add(rectangleObject.getRectangle());
        }

        npcs = new Array<>();
        for(MapObject object : entityObjects){
            if(!"npc".equals(object.getProperties().get("type", String.class))){
                continue;
            }
            float x = object.getProperties().get("x", Float.class);
            float y = object.getProperties().get("y", Float.class);
            // properties set on objects in maps
            String behaviourValue = object.getProperties().get("behaviour", String.class);
            float wanderRadius = object.getProperties().get("wanderRadius", 0.0F, Float.class);
            float interactRadius = object.getProperties().get("interactRadius", 48.0F, Float.class);
            String dialogueFile = object.getProperties().get("dialogue", String.class);
            NpcBehaviour npcBehaviour = "wander".equals(behaviourValue) ? NpcBehaviour.WANDER : NpcBehaviour.STATIC;
            NPC npc = new NPC(x, y, npcBehaviour, wanderRadius, interactRadius, dialogueFile);
            npcs.add(npc);
            interactionSystem.register(npc);
        }

        transitionZones = new Array<>();
        for(MapObject object : entityObjects){
            if(!(object instanceof RectangleMapObject rectObject)){
                continue;
            }
            String targetMapPath = rectObject.getProperties().get("target_map", String.class);
            if(targetMapPath == null){
                continue;
            }
            String zoneSpawnPoint = rectObject.getProperties().get("spawn_point", String.class);
            GameMap targetMap = GameMap.fromPath(targetMapPath);
            Rectangle rect = rectObject.getRectangle();
            transitionZones.add(new TransitionZone(rect,targetMap, zoneSpawnPoint));
        }
    }

    private void updateInteractions(){
        interactionSystem.update(player.x(), player.y());
    }

    private void setupHud(){
        hudBatch = new SpriteBatch();
        hudCamera = new OrthographicCamera();
        shapeRenderer = new ShapeRenderer();
        hudFont = new BitmapFont();
        hudCamera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    private void updateCamera(){
        camera.position.set(player.x(), player.y(), 0);
        float halfW = (camera.viewportWidth * camera.zoom) / 2;
        float halfH = (camera.viewportHeight * camera.zoom) / 2;
        float minX = halfW;
        float maxX = mapPixelWidth - halfW;
        float minY = halfH;
        float maxY = mapPixelHeight - halfH;
        if(maxX > minX){
            camera.position.x = Math.clamp(camera.position.x, minX, maxX);
        }else{
            camera.position.x = mapPixelWidth / 2.0F;
        }

        if(maxY > minY){
            camera.position.y = Math.clamp(camera.position.y, minY, maxY);
        }else{
            camera.position.y = mapPixelHeight / 2.0F;
        }
        float ppu = 1f / camera.zoom;
        camera.position.x = Math.round(camera.position.x * ppu) / ppu;
        camera.position.y = Math.round(camera.position.y * ppu) / ppu;

        camera.update();
    }

    private void renderWorld(){
        mapRenderer.setView(camera);
        mapRenderer.render();
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        player.render(shapeRenderer);
        for(NPC npc : npcs){
            npc.render(shapeRenderer);
        }
        renderIndicators();
        shapeRenderer.end();

    }

    private void renderHud(){
        shapeRenderer.setProjectionMatrix(hudCamera.combined);
        hudBatch.setProjectionMatrix(hudCamera.combined);
        renderEquippedItems();
        renderCoinCount();

        renderDialogue();
        if(pauseOverlay.isVisible()){
            hudBatch.begin();
            pauseOverlay.render(hudBatch);
            hudBatch.end();
        }

        if(settingsOverlay.isVisible()){
            hudBatch.begin();
            settingsOverlay.render(hudBatch);
            hudBatch.end();
        }

        if(inventoryUI.isVisible()){
            inventoryUI.render(hudBatch, shapeRenderer, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        }
        screenFader.render(shapeRenderer, hudCamera.combined);
    }

    private void handleOverlays(){
        togglePauseOverlay();
        toggleInventoryOverlay();
    }

    private void renderIndicators(){
        Interactable activeInteractable = interactionSystem.getActive();
        if(activeInteractable == null){
            return;
        }
        shapeRenderer.setColor(Color.YELLOW);
        shapeRenderer.circle(activeInteractable.x() + 16.0F, activeInteractable.y() + 48.0F, 8.0F);
    }

    private void renderEquippedItems(){
        float slotSize = 32.0F;
        float slotX = 16.0F;
        float weaponSlotY = 16.0F;
        float armourSlotY = weaponSlotY + slotSize + 8.0F;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.rect(slotX, weaponSlotY, slotSize, slotSize);
        shapeRenderer.rect(slotX, armourSlotY, slotSize, slotSize);
        shapeRenderer.end();

        hudBatch.begin();
        hudFont.draw(hudBatch, "W", slotX + 2.0F, weaponSlotY + slotSize + 12.0F);
        hudFont.draw(hudBatch, "A", slotX + 2.0F, armourSlotY + slotSize + 12.0F);
        if(player.getInventory().getWeapon() != null){
            hudFont.draw(hudBatch, player.getInventory().getWeapon().getName(), slotX + 2.0F, weaponSlotY + slotSize - 4.0F);
        }
        if(player.getInventory().getArmour() != null){
            hudFont.draw(hudBatch, player.getInventory().getArmour().getName(), slotX + 2.0F, armourSlotY + slotSize - 4.0F);
        }
        hudBatch.end();
    }

    private void renderCoinCount(){
        String coinText = "Coins: " + player.getCoins();
        float coinsX = Gdx.graphics.getWidth() - 120.0F;
        float coinsY = Gdx.graphics.getHeight() - 16.0F;

        hudBatch.begin();
        hudFont.draw(hudBatch,coinText,coinsX,coinsY);
        hudBatch.end();
    }

    private void handleInteraction(){

        if(activeDialogue != null && activeDialogue.isActive()){
            return;
        }

        Interactable activeInteractable = interactionSystem.getActive();
        if(activeInteractable == null){
            return;
        }

        if(player.getInputHandler().isInteractPressed()){
            activeInteractable.onInteract();
            if(activeInteractable instanceof NPC npc){
                activeDialogue = npc.getDialogueManager();
            }
        }
    }

    private void togglePauseOverlay(){
        // if player in dialogue with NPC, exit dialogue rather than pause game when ESC pressed
        if(player.getInputHandler().escKeyPressed() && activeDialogue != null && activeDialogue.isActive()){
            activeDialogue.cancel();
            dialogueUI.reset();
            activeDialogue = null;
            return;
        }

        // pause game when ESC pressed
        if(player.getInputHandler().escKeyPressed()){
            if(pauseOverlay.isVisible()){
                pauseOverlay.setInvisible();
            }else{
                pauseOverlay.setVisible();
            }
        }
    }

    private void toggleInventoryOverlay(){
        if(player.getInputHandler().isInventoryKeyPressed()){
            inventoryUI.toggle();
        }
    }

    private void updateDialogue(){
        if(activeDialogue == null || !activeDialogue.isActive()){
            activeDialogue = null;
            dialogueUI.reset();
            return;
        }


        DialogueNode node = activeDialogue.getCurrentNode();
        dialogueUI.updateMouseHover(node, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        int selected = dialogueUI.update(node, player.getInputHandler());
        if(selected >= 0){
            activeDialogue.advance(selected);
        }
    }

    private void renderDialogue(){
        if(activeDialogue == null || !activeDialogue.isActive()){
            return;
        }

        dialogueUI.render(activeDialogue.getCurrentNode(), hudBatch, shapeRenderer, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    private void checkTransitionZones(){
        if(transitioning){
            return;
        }
        for(TransitionZone transitionZone : transitionZones){
            if(!player.getPlayerHitbox().overlaps(transitionZone.getRect())){
                continue;
            }
            pendingMap = transitionZone.getTargetMap();
            pendingSpawn = transitionZone.getSpawnPoint();
            transitioning = true;
            mapSwapped = false;
            screenFader.startFadeOut();
            return;
        }
    }

    private void updateTransition(float deltaTime){
        if(!transitioning){
            return;
        }

        screenFader.update(deltaTime);
        if(screenFader.isBlack() && !mapSwapped){
            reinitialiseMap(pendingMap, pendingSpawn);
            mapSwapped = true;
            screenFader.startFadeIn();
        }

        if(!screenFader.isFading()){
            transitioning = false;
        }
    }

    private void reinitialiseMap(GameMap map, String spawnPoint){
        mapRenderer.dispose();
        interactionSystem.clear();
        activeDialogue = null;
        TiledMap tiledMap = ((Main) getGame()).getMapLoader().get(map);
        currentMap = map;
        setupMap(tiledMap);
        setupEntities(tiledMap, spawnPoint);
    }

    private boolean isGamePaused(){
        return pauseOverlay.isVisible() || settingsOverlay.isVisible() || inventoryUI.isVisible();
    }
}

