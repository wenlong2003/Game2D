package object;

import Main.GamePanel;
import entity.Entity;

public class OBJ_BronzeCoin extends Entity {

    public static final String objName = "Bronze Coin";

    GamePanel gp;
    public OBJ_BronzeCoin(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_pickupOnly;
        name = objName;
        value = 1;
        down1 = setup("/objects/bronze_coin", gp.tileSize, gp.tileSize);
        description = "A coin that be use to\npurchase items";
    }
    public boolean use(Entity entity) {
        gp.playSE(1);
        gp.ui.addMessage("Coin +" + value);
        gp.player.coin += value;

        return true;
    }
}
