package object;

import Main.GamePanel;
import entity.Entity;

public class OBJ_CircleShield extends Entity {

    public static final String objName = "Circle Shield";

    public OBJ_CircleShield(GamePanel gp) {
        super(gp);

        type = type_shield;
        name = objName;
        down1 = setup("/objects/circle_shield", gp.tileSize, gp.tileSize);

        defenseValue = 2;
        description = "A circular shield\nbut weaker than a \nnormal shield";
        price = 150;
    }
}
