package entity;

import Main.GamePanel;

import java.awt.*;
import java.util.Random;

public class NPC_OldMan extends Entity {

    public NPC_OldMan(GamePanel gp) {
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

        dialogueSet = -1;

        getImage();
        setDialogue();
    }

    public void getImage() {
        up1 = setup("/npc/Back", gp.tileSize, gp.tileSize);
        up2 = setup("/npc/Back2", gp.tileSize, gp.tileSize);
        down1 = setup("/npc/Front", gp.tileSize, gp.tileSize);
        down2 = setup("/npc/Front2", gp.tileSize, gp.tileSize);
        left1 = setup("/npc/Left", gp.tileSize, gp.tileSize);
        left2 = setup("/npc/Left2", gp.tileSize, gp.tileSize);
        right1 = setup("/npc/Right", gp.tileSize, gp.tileSize);
        right2 = setup("/npc/Right2", gp.tileSize, gp.tileSize);
    }

    public void setDialogue() {
        dialogues[0][0] = "Hello, Welcome to this World.";
        dialogues[0][1] = "So you've come to this island\nto find the treasure.";
        dialogues[0][2] = "I used to be a great wizard but \nnow... I'm a bit too old for \ntaking an adventure.";
        dialogues[0][3] = "Well, good luck on your \njourney.";

        dialogues[1][0] = "If you need help you can\nalways ask me.";
        dialogues[1][1] = "I heard there is a secret place\nthat leads to a a merchant\nHe lives in another world.";

        dialogues[2][0] = "I spotted a chest somewhere around\nthis island, can you find it?";

        dialogues[3][0] = "There is a mysterious door that\nrequires a key to open it, could you\nhelp me open it?";

        dialogues[4][0] = "I see that you are hurt try to\nrecover health at the pond";

    }

    public void setAction() {

        if (onPath) {

            //Set Destination for the npc
//            int goalCol = 40;
//            int goalRow = 23;

            //Follow the Player
            int goalCol = (gp.player.worldX + gp.player.solidArea.x)/gp.tileSize;
            int goalRow = (gp.player.worldY + gp.player.solidArea.y)/gp.tileSize;

            searchPath(goalCol, goalRow);

        } else {
            actionLockCounter++;

            if (actionLockCounter == 120) {
                Random random = new Random();
                int i = random.nextInt(100) + 1;

                if (i <= 25) {
                    direction = "up";
                }
                if (i > 25 && i <= 50) {
                    direction = "down";
                }
                if (i > 50 && i <= 75) {
                    direction = "left";
                }
                if (i > 75 && i <= 100) {
                    direction = "right";
                }
                actionLockCounter = 0;
            }
        }
    }

    public void speak() {
        //Do this character-specific stuff
        facePlayer();
        startDialogue(this, dialogueSet);
        dialogueSet++;

        if(dialogues[dialogueSet][0] == null) {
            dialogueSet = 0;
        }
//        onPath = true;
    }
}
