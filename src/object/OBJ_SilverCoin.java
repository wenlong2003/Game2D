package object;

import Main.GamePanel;
import entity.Entity;

public class OBJ_SilverCoin extends Entity {

    public static final String objName = "Silver Coin";
    GamePanel gp;

    public OBJ_SilverCoin(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_pickupOnly;
        name = objName;
        value = 5;
        down1 = setup("/objects/silver_coin", gp.tileSize, gp.tileSize);
        description = "A coin that is worth\nmore than a bronze coin";
    }
    public boolean use(Entity entity) {
        gp.playSE(1);
        gp.ui.addMessage("Coin +" + value);
        gp.player.coin += value;
        return true;
    }
}
