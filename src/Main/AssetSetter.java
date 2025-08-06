package Main;

import Monster.MON_Orc;
import Monster.MON_Slime;
import data.Progress;
import entity.NPC_Merchant;
import entity.NPC_OldMan;
import object.*;
import tile_interactive.IT_DryTree;


public class AssetSetter {

    GamePanel gp;

    public AssetSetter (GamePanel gp) {
        this.gp = gp;
    }

    public void setObject () {
        int i = 0;
        int mapNum = 0;

        gp.obj[mapNum][i] = new OBJ_Axe(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 23;
        gp.obj[mapNum][i].worldY = gp.tileSize * 10;
        i++;

        gp.obj[mapNum][i] = new OBJ_Lantern(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 24;
        gp.obj[mapNum][i].worldY = gp.tileSize * 10;
        i++;

        gp.obj[mapNum][i] = new OBJ_Door(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 38;
        gp.obj[mapNum][i].worldY = gp.tileSize * 15;
        i++;

        gp.obj[mapNum][i] = new OBJ_Chest(gp);
        gp.obj[mapNum][i].setLoot(new OBJ_Key(gp));
        gp.obj[mapNum][i].worldX = gp.tileSize * 38;
        gp.obj[mapNum][i].worldY = gp.tileSize * 12;

    }
    public void setNPC() {
        int i = 0;
        int mapNum = 0;
        gp.npc[mapNum][i] = new NPC_OldMan(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 23;
        gp.npc[mapNum][i].worldY = gp.tileSize * 10;

        mapNum = 2;
        i = 0;
        gp.npc[mapNum][i] = new NPC_Merchant(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 22;
        gp.npc[mapNum][i].worldY = gp.tileSize * 20;

    }
    public void setMonster() {
        int i = 0;
        int mapNum = 0;
        gp.monster[mapNum][i] = new MON_Slime(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 21;
        gp.monster[mapNum][i].worldY = gp.tileSize * 35;
        i++;
        gp.monster[mapNum][i] = new MON_Slime(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 22;
        gp.monster[mapNum][i].worldY = gp.tileSize * 35;
        i++;
        gp.monster[mapNum][i] = new MON_Slime(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 23;
        gp.monster[mapNum][i].worldY = gp.tileSize * 35;
        i++;
        gp.monster[mapNum][i] = new MON_Slime(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 20;
        gp.monster[mapNum][i].worldY = gp.tileSize * 35;
        i++;
        gp.monster[mapNum][i] = new MON_Slime(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 24;
        gp.monster[mapNum][i].worldY = gp.tileSize * 10;
        i++;
        mapNum++;

        if(!Progress.orcLordDefeated) {
            gp.monster[mapNum][i] = new MON_Orc(gp);
            gp.monster[mapNum][i].worldX = gp.tileSize * 22;
            gp.monster[mapNum][i].worldY = gp.tileSize * 13;
            i++;
        }

    }

    public void setInteractiveTile() {
        int i = 0;
        int mapNum = 0;

        gp.iTile[mapNum][i] = new IT_DryTree(gp, 16, 19); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 15, 19); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 14, 19); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 13, 19); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 12, 19); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 11, 19); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 10, 19); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 9, 19); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 9, 18); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 9, 17); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 9, 16); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 9, 15); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 9, 14); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 9, 13); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 9, 12); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 9, 11); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 33, 34); i++;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 34, 34); i++;


    }
}
