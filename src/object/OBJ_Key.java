package object;

import Main.GamePanel;
import entity.Entity;

public class OBJ_Key extends Entity {

    public static final String objName = "Key";
    GamePanel gp;

    public OBJ_Key (GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_consumable;
        name = objName;
        down1 = setup("/objects/key", gp.tileSize, gp.tileSize);

        description = "[" + name + "]\nIt is used to open \na door.";
        price = 200;
        stackable = true;
        setDialogue();
    }

    public void setDialogue() {
        dialogues[0][0] = "You used the " + name + " and open the door.";
        dialogues[1][0] = "There is no door nearby to use\nthis " + name + ".";
    }

    public boolean use(Entity entity) {
        int objIndex = getDetected(entity, gp.obj, "Door");

        if(objIndex != 999) {
            startDialogue(this, 0);
            gp.playSE(3);
            gp.obj[gp.currentMap][objIndex] = null;
            return true;

        } else {
            startDialogue(this, 1);
            return false;
        }
    }
}
