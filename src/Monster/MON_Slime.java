package Monster;

import Main.GamePanel;
import entity.Entity;
import object.OBJ_BronzeCoin;
import object.OBJ_GoldCoin;
import object.OBJ_SilverCoin;
import object.OBJ_SlimeBall;

import java.util.Random;

public class MON_Slime extends Entity {

    GamePanel gp;
    int actionLockCounter = 0;

    public MON_Slime(GamePanel gp) {
        super(gp);

        this.gp = gp;

        type = type_monster;
        name = "Slime";
        defaultSpeed = 1;
        speed = defaultSpeed;
        maxLife = 6;
        life = maxLife;
        attack = 1;
        defense = 0;
        exp = 1;
        //projectile = new OBJ_SlimeBall(gp);

        solidArea.x = 3;
        solidArea.y = 10;
        solidArea.width = 42;
        solidArea.height = 30;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
    }

    public void getImage() {
        up1 = setup("/monster/up", gp.tileSize, gp.tileSize);
        up2 = setup("/monster/up2", gp.tileSize, gp.tileSize);
        down1 = setup("/monster/down", gp.tileSize, gp.tileSize);
        down2 = setup("/monster/down2", gp.tileSize, gp.tileSize);
        left1 = setup("/monster/left", gp.tileSize, gp.tileSize);
        left2 = setup("/monster/left2", gp.tileSize, gp.tileSize);
        right1 = setup("/monster/right", gp.tileSize, gp.tileSize);
        right2 = setup("/monster/right2", gp.tileSize, gp.tileSize);
    }

    public void setAction() {

        if(onPath) {

            //Stop chasing after x tiles
            checkStopChasingOrNot(gp.player, 10, 100);
            //Search direction to go
            searchPath(getGoalCol(gp.player), getGoalRow(gp.player));
            //Shoot projectile
            //checkShootOrNot(200, 30);

        } else {
            //check if it starts chasing
            checkStartChasingOrNot(gp.player, 5, 100);
            //get a random direction
            getRandomDirection();
        }
    }

    public void damageReaction() {
        actionLockCounter = 0;

        //Not Passive
//        direction = gp.player.direction;

        //Passive
        onPath = true;
    }

    public void checkDrop() {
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
