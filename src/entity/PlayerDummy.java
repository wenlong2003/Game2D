package entity;

import Main.GamePanel;

public class PlayerDummy extends Entity {

    public static final String npcName = "Dummy";

    public PlayerDummy(GamePanel gp) {
        super(gp);

        name = npcName;
        getImage();
    }

    public void getImage() {
        up1 = setup("/player/Back1", gp.tileSize, gp.tileSize);
        up2 = setup("/player/Back2", gp.tileSize, gp.tileSize);
        down1 = setup("/player/Front1", gp.tileSize, gp.tileSize);
        down2 = setup("/player/Front2", gp.tileSize, gp.tileSize);
        left1 = setup("/player/Left", gp.tileSize, gp.tileSize);
        left2 = setup("/player/Left2", gp.tileSize, gp.tileSize);
        right1 = setup("/player/Right", gp.tileSize, gp.tileSize);
        right2 = setup("/player/Right2", gp.tileSize, gp.tileSize);
    }
}
