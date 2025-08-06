package object;

import Main.GamePanel;
import entity.Entity;

public class OBJ_Heart extends Entity {

    public static final String objName = "Heart";

    public OBJ_Heart(GamePanel gp) {
        super(gp);

        name = objName;
        image = setup("/objects/full_heart", gp.tileSize, gp.tileSize);
        image2 = setup("/objects/half_heart", gp.tileSize, gp.tileSize);
        image3 = setup("/objects/empty_heart", gp.tileSize, gp.tileSize);
    }
}
