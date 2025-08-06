package Main;

import Monster.MON_Orc;
import entity.Player;
import entity.PlayerDummy;
import object.OBJ_Door;

import java.awt.*;
import java.util.Objects;

public class CutsceneManager {

    GamePanel gp;
    Graphics2D g2;
    public int sceneNum;
    public int scenePhase;
    int counter = 0;
    float alpha = 0f;
    int y;

    //Scene Number
    public final int NA = 0;
    public final int orcLord = 1;
    public final int ending = 2;

    public CutsceneManager (GamePanel gp) {
        this.gp = gp;
    }

    public void draw(Graphics2D g2) {
        this.g2 = g2;

        switch (sceneNum) {
            case orcLord: scene_orcLord(); break;
            case ending: ending(); break;
        }
    }

    public void scene_orcLord() {
        if(scenePhase == 0) {
            gp.bossBattleOn = true;

            for(int i = 0; i < gp.obj[1].length; i++) {

                if(gp.obj[gp.currentMap][i] == null) {
                    gp.obj[gp.currentMap][i] = new OBJ_Door(gp);
                    gp.obj[gp.currentMap][i].worldX = gp.tileSize * 24;
                    gp.obj[gp.currentMap][i].worldY = gp.tileSize * 22;
                    gp.playSE(3);
                    gp.obj[gp.currentMap][i].temp = true;
                    break;
                }
            }

//            //Search for an available spot
            for(int i = 0; i < gp.npc[1].length; i++) {
                if(gp.npc[gp.currentMap][i] == null) {
                    gp.npc[gp.currentMap][i] = new PlayerDummy(gp);
                    gp.npc[gp.currentMap][i].worldX = gp.player.worldX;
                    gp.npc[gp.currentMap][i].worldY = gp.player.worldY;
                    gp.npc[gp.currentMap][i].direction = gp.player.direction;
                    break;

                }
            }
            gp.player.drawing = false;
            scenePhase++;
        }
        if(scenePhase == 1) {
            gp.player.worldY -= 2;

            if(gp.player.worldY < gp.tileSize * 14) {
                scenePhase++;
            }
        }

        if(scenePhase == 2) {
            for(int i = 0; i < gp.monster[1].length; i++) {

                if(gp.monster[gp.currentMap][i] != null &&
                        Objects.equals(gp.monster[gp.currentMap][i].name, MON_Orc.monName)) {

                    gp.monster[gp.currentMap][i].sleep = false;
                    gp.ui.npc = gp.monster[gp.currentMap][i];
                    scenePhase++;
                    break;
                }
            }
        }
        if(scenePhase == 3) {
            gp.ui.drawDialogueScreen();
        }
        if(scenePhase == 4) {
            for(int i = 0; i < gp.npc[1].length; i++) {

                if(gp.npc[gp.currentMap][i] != null &&
                        Objects.equals(gp.npc[gp.currentMap][i].name, PlayerDummy.npcName)) {

                    gp.player.worldX = gp.npc[gp.currentMap][i].worldX;
                    gp.player.worldY = gp.npc[gp.currentMap][i].worldY;

                    gp.npc[gp.currentMap][i] = null;
                    break;
                }
            }

            gp.player.drawing = true;

            sceneNum = NA;
            scenePhase = 0;
            gp.gameState = gp.playState;

            gp.stopMusic();
            gp.playMusic(21);
        }
    }

    public void ending() {

    }
}
