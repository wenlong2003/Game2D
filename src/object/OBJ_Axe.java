package object;

import Main.GamePanel;
import entity.Entity;

public class OBJ_Axe extends Entity {

    public static final String objName = "Wooden Axe";

    public OBJ_Axe(GamePanel gp) {
        super(gp);

        type = type_axe;
        name = objName;
        down1 = setup("/objects/axe", gp.tileSize, gp.tileSize);

        attackValue = 2;
        knockBackPower = 5;
        attackArea.width = 30;
        attackArea.height = 30;
        motion1_duration = 15;
        motion2_duration = 25;

        description = "A wooden axe that is\nused to cut trees";
        price = 50;
    }
}
