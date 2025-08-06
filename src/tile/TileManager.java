package tile;

import Main.GamePanel;
import Main.UtilityTool;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Objects;

public class TileManager {
    GamePanel gp;
    public Tile[] tile;
    public int[][][] mapTileNum;
    boolean drawPath = true;

    public TileManager(GamePanel gp) {
        this.gp = gp;

        tile = new Tile[100];
        mapTileNum = new int [gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];

        getTileImage();
        loadMap("/maps/worldMap2.txt", 0);
        loadMap("/maps/caveMap.txt", 1);
        loadMap("/maps/houseMap.txt", 2);
    }

    public void getTileImage() {

        //Placeholder
        setup(0, "edgeCornerTL", false);
        setup(1, "edgeCornerTL", false);
        setup(2, "edgeCornerTL", false);
        setup(3, "edgeCornerTL", false);
        setup(4, "edgeCornerTL", false);
        setup(5, "edgeCornerTL", false);
        setup(6, "edgeCornerTL", false);
        setup(7, "edgeCornerTL", false);
        setup(8, "edgeCornerTL", false);
        setup(9, "edgeCornerTL", false);

        //Water Hollow
        setup(10, "edgeCornerTL", true);
        setup(11, "edgeT", true);
        setup(12, "edgeCornerTR", true);
        setup(13, "edgeCornerBL", true);
        setup(14, "edgeB", true);
        setup(15, "edgeCornerBR", true);
        setup(16, "edgeL", true);
        setup(17, "edgeR", true);

        //Road
        setup(18, "grassSideTL", false);
        setup(19, "grassSideT", false);
        setup(20, "grassSideTR", false);
        setup(21, "grassSideL", false);
        setup(22, "grassSideR", false);
        setup(23, "grassSideBL", false);
        setup(24, "grassSideB", false);
        setup(25, "grassSideBR", false);

        //Water Edge
        setup(26, "waterEdgeT", true);
        setup(27, "waterEdgeTL", true);
        setup(28, "waterEdgeTR", true);
        setup(29, "waterEdgeL", true);
        setup(30, "waterEdgeR", true);
        setup(31, "waterEdgeBL", true);
        setup(32, "waterEdgeB", true);
        setup(33, "waterEdgeBR", true);

        //Extras
        setup(34, "water", true);
        setup(35, "grass1", false);
        setup(36, "grass2", false);
        setup(37, "island", true);
        setup(38, "rock", true);
        setup(39, "sand", false);
        setup(40, "tree", true);
        setup(41, "wall", true);
        setup(42, "dirt", false);
        setup(43, "water2", true);

        //Water Corner
        setup(44, "waterCornerTL", true);
        setup(45, "waterCornerTR", true);
        setup(46, "waterCornerBL", true);
        setup(47, "waterCornerBR", true);

        //Path corner
        setup(48, "grassCornerTL", false);
        setup(49, "grassCornerTR", false);
        setup(50, "grassCornerBL", false);
        setup(51, "grassCornerBR", false);

        //Cave
        setup(52, "TL_Cave", true);
        setup(53, "T1_Cave", true);
        setup(54, "T2_Cave", true);
        setup(55, "TR_Cave", true);
        setup(56, "L_Cave", true);
        setup(57, "R_Cave", true);
        setup(58, "BL_Cave", true);
        setup(59, "B_Cave", true);
        setup(60, "BR_Cave", true);
        setup(61, "Cave_Floor2", false);
        setup(62, "TBlank_Cave2", true);

        //House
        setup(63, "TL_House", true);
        setup(64, "TR_House", true);
        setup(65, "TB_House", true);
        setup(66, "LR_House", true);
        setup(67, "BL_House", true);
        setup(68, "BR_House", true);
        setup(69, "wood_floor", false);
        setup(70, "Background_House", true);
        setup(71, "table", true);

        //Stairs
        setup(72, "cave_stairs", false);
        setup(73, "stairs_right", false);

        //Extra Cave Floor
        setup(74, "Cave_Floor", false);
        setup(75, "TBlank_Cave", true);

        setup(76, "Cave_Edge_TL", true);
        setup(77, "Cave_Edge_TR", true);
        setup(78, "Cave_Edge_BL", true);
        setup(79, "Cave_Edge_BR", true);
        setup(80, "Cave_Edge_T", true);

        setup(81, "Cave_Edge_TTL", true);
        setup(82, "Cave_Edge_TTR", true);

    }

    public void setup(int index, String imageName, boolean collision) {

        UtilityTool uTool = new UtilityTool();
        try {
            tile[index] = new Tile();
            tile[index].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/tiles/" + imageName +".png")));
            tile[index].image = uTool.scaleImage(tile[index].image,gp.tileSize,gp.tileSize);
            tile[index].collision = collision;
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void loadMap (String filePath, int map) {
        try{
            InputStream is = getClass().getResourceAsStream(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col = 0;
            int row = 0;

            while (col < gp.maxWorldCol && row < gp.maxWorldRow) {
                String line = br.readLine();
                while (col < gp.maxWorldCol) {
                    String [] numbers  = line.split(" ");

                    int num = Integer.parseInt(numbers[col]);
                    mapTileNum[map][col][row] = num;
                    col++;
                }
                if (col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                }
            }
            br.close();
        }catch(Exception ignored) {
        }
    }

    public void draw(Graphics2D g2) {
        int worldCol = 0;
        int worldRow = 0;

        while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {

            int tileNum = mapTileNum[gp.currentMap][worldCol][worldRow];

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;

            if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
                worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
                worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
                worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

                g2.drawImage(tile[tileNum].image, screenX, screenY,null);
            }
            worldCol++;

            if (worldCol == gp.maxWorldCol) {
                worldCol = 0;
                worldRow++;
            }
        }
        //Debugging follow-up mechanics
//        if(drawPath) {
//            g2.setColor(new Color(255,0,0,70));
//            for(int i = 0; i < gp.pFinder.pathList.size(); i++) {
//                int worldX = gp.pFinder.pathList.get(i).col * gp.tileSize;
//                int worldY = gp.pFinder.pathList.get(i).row * gp.tileSize;
//                int screenX = worldX - gp.player.worldX + gp.player.screenX;
//                int screenY = worldY - gp.player.worldY + gp.player.screenY;
//
//                g2.fillRect(screenX,screenY, gp.tileSize, gp.tileSize);
//            }
//        }
    }
}
