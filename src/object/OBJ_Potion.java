package object;

import Main.GamePanel;
import entity.Entity;

public class OBJ_Potion extends Entity {

    public static final String objName = "Healing Potion";
    GamePanel gp;

    public OBJ_Potion(GamePanel gp) {
        super(gp);
        this.gp = gp;


        type = type_consumable;
        name = objName;
        value = 2;
        down1= setup("/objects/potion", gp.tileSize, gp.tileSize);

        description = "Consume it and it \nwill restore " + value + " HP";
        stackable = true;
        price = 20;
        setDialogue();
    }

    public void setDialogue() {
        dialogues[0][0]= "You drink the " + name;
    }
    public boolean use(Entity entity) {
        startDialogue(this, 0);
        entity.life += value;

        if(gp.player.life > gp.player.maxLife) {
            gp.player.life = gp.player.maxLife;
        }
        gp.playSE(2);

        return true;
    }
}
