package object;

import Main.GamePanel;
import entity.Entity;

public class OBJ_Mana extends Entity {

    public static final String objName = "Mana";
    GamePanel gp;

    public OBJ_Mana(GamePanel gp) {
        super(gp);
        this.gp = gp;

        name = objName;
        image = setup("/objects/mana", gp.tileSize, gp.tileSize);
        image2 = setup("/objects/mana_empty", gp.tileSize, gp.tileSize);
    }
}
