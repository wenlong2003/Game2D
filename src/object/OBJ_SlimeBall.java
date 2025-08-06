package object;

import Main.GamePanel;
import entity.Entity;
import entity.Projectile;

import java.awt.*;

public class OBJ_SlimeBall extends Projectile {

    public static final String objName = "Slime Ball";
    GamePanel gp;

    public OBJ_SlimeBall(GamePanel gp) {
        super(gp);

        this.gp = gp;

        name = objName;
        speed = 7;
        maxLife = 80;
        life = maxLife;
        attack = 2;
        useCost = 1;
        alive = false;
        getImage();

        description = "A slimy ball\ndrop from slimes";
        price = 10;
    }
    public void getImage() {
        up1 = setup("/projectile/slime_ball", gp.tileSize, gp.tileSize);
        up2 = setup("/projectile/slime_ball", gp.tileSize, gp.tileSize);
        down1 = setup("/projectile/slime_ball", gp.tileSize, gp.tileSize);
        down2 = setup("/projectile/slime_ball", gp.tileSize, gp.tileSize);
        left1 = setup("/projectile/slime_ball", gp.tileSize, gp.tileSize);
        left2 = setup("/projectile/slime_ball", gp.tileSize, gp.tileSize);
        right1 = setup("/projectile/slime_ball", gp.tileSize, gp.tileSize);
        right2 = setup("/projectile/slime_ball", gp.tileSize, gp.tileSize);
    }
    public boolean haveResource(Entity user) {
        return user.ammo >= useCost;
    }

    public void subtractResource(Entity user) {
        user.ammo -= useCost;
    }

    public Color getParticleColor() {
        return new Color(0,160,50);
    }

    public int getParticleSize() {
        return 10;
    }

    public int getParticleSpeed() {
        return 1;
    }

    public int getParticleMaxLife() {
        return 20;
    }
}
