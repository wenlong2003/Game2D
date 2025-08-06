package object;

import Main.GamePanel;
import entity.Entity;

public class OBJ_GoldCoin extends Entity {

    public static final String objName = "Gold Coin";
    GamePanel gp;

    public OBJ_GoldCoin(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_pickupOnly;
        name = objName;
        value = 20;
        down1 = setup("/objects/gold_coin", gp.tileSize, gp.tileSize);
        description = "This " + name + " is\nworth a lot";
    }
    public boolean use(Entity entity) {
        gp.playSE(1);
        gp.ui.addMessage("Coin +" + value);
        gp.player.coin += value;
        return true;
    }
}
