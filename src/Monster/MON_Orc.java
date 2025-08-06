package Monster;

import Main.GamePanel;
import data.Progress;
import entity.Entity;
import entity.PlayerDummy;
import object.OBJ_BronzeCoin;
import object.OBJ_Door;
import object.OBJ_GoldCoin;
import object.OBJ_SilverCoin;

import java.util.Objects;
import java.util.Random;

public class MON_Orc extends Entity {

    GamePanel gp;
    public static final String monName = "Orc Lord";

    public MON_Orc(GamePanel gp) {
        super(gp);

        this.gp = gp;

        type = type_monster;
        boss = true;
        name = monName;
        defaultSpeed = 1;
        speed = defaultSpeed;
        maxLife = 50;
        life = maxLife;
        attack = 10;
        defense = 2;
        exp = 50;
        knockBackPower = 5;
        sleep = true;

        int size = gp.tileSize * 5;

        solidArea.x = 48;
        solidArea.y = 48;
        solidArea.width = size - 48 * 2;
        solidArea.height = size - 48;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        attackArea.width = 170;
        attackArea.height = 170;
        motion1_duration = 25;
        motion2_duration = 50;

        getImage();
        getAttackImage();
        setDialogue();
    }

    public void getImage() {
        int i = 5;

        if(!inRage) {
            up1 = setup("/monster/orc_up1", gp.tileSize * i, gp.tileSize * i);
            up2 = setup("/monster/orc_up2", gp.tileSize * i, gp.tileSize * i);
            down1 = setup("/monster/orc_down1", gp.tileSize * i, gp.tileSize * i);
            down2 = setup("/monster/orc_down2", gp.tileSize * i, gp.tileSize * i);
            left1 = setup("/monster/orc_left1", gp.tileSize * i, gp.tileSize * i);
            left2 = setup("/monster/orc_left2", gp.tileSize * i, gp.tileSize * i);
            right1 = setup("/monster/orc_right1", gp.tileSize * i, gp.tileSize * i);
            right2 = setup("/monster/orc_right2", gp.tileSize * i, gp.tileSize * i);
        }
        //Add on later
//        if(inRage) {
//            up1 = setup("/monster/orc_up1", gp.tileSize * i, gp.tileSize * i);
//            up2 = setup("/monster/orc_up2", gp.tileSize * i, gp.tileSize * i);
//            down1 = setup("/monster/orc_down1", gp.tileSize * i, gp.tileSize * i);
//            down2 = setup("/monster/orc_down2", gp.tileSize * i, gp.tileSize * i);
//            left1 = setup("/monster/orc_left1", gp.tileSize * i, gp.tileSize * i);
//            left2 = setup("/monster/orc_left2", gp.tileSize * i, gp.tileSize * i);
//            right1 = setup("/monster/orc_right1", gp.tileSize * i, gp.tileSize * i);
//            right2 = setup("/monster/orc_right2", gp.tileSize * i, gp.tileSize * i);
//        }


    }

    public void getAttackImage() {
        int i = 5;
        attackUp1 = setup("/monster/orc_attack_up1", gp.tileSize * i, gp.tileSize * i * 2);
        attackUp2 = setup("/monster/orc_attack_up2", gp.tileSize * i, gp.tileSize * i * 2);
        attackDown1 = setup("/monster/orc_attack_down1", gp.tileSize * i, gp.tileSize * i * 2);
        attackDown2 = setup("/monster/orc_attack_down2", gp.tileSize * i, gp.tileSize * i * 2);
        attackRight1 = setup("/monster/orc_attack_right1", gp.tileSize * i * 2, gp.tileSize * i);
        attackRight2 = setup("/monster/orc_attack_right2", gp.tileSize * i * 2, gp.tileSize * i);
        attackLeft1 = setup("/monster/orc_attack_left1", gp.tileSize * i * 2, gp.tileSize * i);
        attackLeft2 = setup("/monster/orc_attack_left2", gp.tileSize * i * 2, gp.tileSize * i);
    }

    public void setDialogue() {

        dialogues[0][0] = "No one is going to defeat me!";
        dialogues[0][1] = "I will kill you!";
        dialogues[0][2] = "This is going to be your end!";

    }

    public void setAction() {

        if (!inRage && life < maxLife/2) {
             inRage = true;
             getImage();
             getAttackImage();
             defaultSpeed++;
             speed = defaultSpeed;
             attack *= 2;
        }

        if(getTileDistance(gp.player) < 10) {
            moveTowardPlayer(60);
        } else {
            //get a random direction
            getRandomDirection();
        }

        //check if it attacks
        if(!attacking) {
            checkAttackOrNot(60,gp.tileSize * 10, gp.tileSize * 5);
        }
    }

    public void damageReaction() {
        actionLockCounter = 0;
    }

    public void checkDrop() {

        gp.bossBattleOn = false;
        Progress.orcLordDefeated = true;

        gp.stopMusic();
        gp.playMusic(20);

        for(int i = 0; i < gp.obj[1].length; i++) {

            if(gp.obj[gp.currentMap][i] != null && gp.obj[gp.currentMap][i].name.equals(OBJ_Door.objName)) {
                gp.playSE(3);
                gp.obj[gp.currentMap][i] = null;
            }
        }

        //probability of drop
        int i = new Random().nextInt(100) + 1;

        //Set monster drop, and drop rate
        if (i <= 25) {
            return;
        } else if (i <= 80) {
            dropItem(new OBJ_BronzeCoin(gp));
        } else if (i <= 90) {
            dropItem(new OBJ_SilverCoin(gp));
        } else if (i <= 95) {
            dropItem(new OBJ_GoldCoin(gp));
        }
        //include another drop in here (rare item) "although it is 5% chance"
    }
}
