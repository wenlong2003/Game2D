package entity;

import Main.GamePanel;
import object.*;

import java.awt.*;

public class NPC_Merchant extends Entity{

    public NPC_Merchant(GamePanel gp) {

        super(gp);

        direction = "down";
        speed = 1;

        solidArea = new Rectangle();
        solidArea.x = 12;
        solidArea.y = 24;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 24;
        solidArea.height = 24;

        getImage();
        setDialogue();
        setItems();
    }

    public void getImage() {
        up1 = setup("/npc/merchant_front", gp.tileSize, gp.tileSize);
        up2 = setup("/npc/merchant_front2", gp.tileSize, gp.tileSize);
        down1 = setup("/npc/merchant_front", gp.tileSize, gp.tileSize);
        down2 = setup("/npc/merchant_front2", gp.tileSize, gp.tileSize);
        left1 = setup("/npc/merchant_front", gp.tileSize, gp.tileSize);
        left2 = setup("/npc/merchant_front2", gp.tileSize, gp.tileSize);
        right1 = setup("/npc/merchant_front", gp.tileSize, gp.tileSize);
        right2 = setup("/npc/merchant_front2", gp.tileSize, gp.tileSize);
    }

    public void setDialogue() {
        dialogues[0][0] = "Hello, Traveler are you\nlooking for something.";
        dialogues[1][0] = "Come back again, next time!";
        dialogues[2][0] = "You don't have enough coin!";
        dialogues[3][0] = "You cannot carry any more items!";
        dialogues[4][0] = "You cannot sell an equipped item!";
    }

    public void setItems() {
        inventory.add(new OBJ_Potion(gp));
        inventory.add(new OBJ_Key(gp));
        inventory.add(new OBJ_Sword_Normal(gp));
        inventory.add(new OBJ_Axe(gp));
        inventory.add(new OBJ_CircleShield(gp));
    }

    public void speak() {
        facePlayer();
        gp.gameState = gp.tradeState;
        gp.ui.npc = this;
    }
}
