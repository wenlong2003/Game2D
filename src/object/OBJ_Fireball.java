package object;

import Main.GamePanel;
import entity.Entity;
import entity.Projectile;

import java.awt.*;

public class OBJ_Fireball extends Projectile {

    public static final String objName = "Fireball";
    GamePanel gp;

    public OBJ_Fireball(GamePanel gp) {
        super(gp);

        this.gp = gp;

        name = objName;
        speed = 5;
        maxLife = 80;
        life = maxLife;
        attack = 1;
        knockBackPower = 0;
        useCost = 1;
        alive = false;
        getImage();
    }
    public void getImage() {
        up1 = setup("/projectile/FB_up", gp.tileSize, gp.tileSize);
        up2 = setup("/projectile/FB_up2", gp.tileSize, gp.tileSize);
        down1 = setup("/projectile/FB_down", gp.tileSize, gp.tileSize);
        down2 = setup("/projectile/FB_down2", gp.tileSize, gp.tileSize);
        left1 = setup("/projectile/FB_left", gp.tileSize, gp.tileSize);
        left2 = setup("/projectile/FB_left2", gp.tileSize, gp.tileSize);
        right1 = setup("/projectile/FB_right", gp.tileSize, gp.tileSize);
        right2 = setup("/projectile/FB_right2", gp.tileSize, gp.tileSize);
    }

    public boolean haveResource(Entity user) {
        return user.mana >= useCost;
    }

    public void subtractResource(Entity user) {
        user.mana -= useCost;
    }

    public Color getParticleColor() {
        return new Color(240,50,0);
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
