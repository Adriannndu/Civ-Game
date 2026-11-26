package civilizationgame;

import javax.swing.JPanel;
import java.awt.Dimension;

import java.awt.Graphics;
import java.awt.Color;

public class MapPanel extends JPanel {
    private final Map gameMap;
    private final int tileSize;
    private final int width;
    private final int height;
    private final int panelWidth;
    private final int panelHeight;

    public MapPanel(Map gameMap, int tileSize) {
        this.gameMap = gameMap;
        this.tileSize = tileSize;
        this.width = gameMap.getWidth();
        this.height = gameMap.getHeight();
        this.panelWidth = width * tileSize;
        this.panelHeight = height * tileSize;

        setPreferredSize(new Dimension(panelWidth, panelHeight));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int i = 0; i < height; i ++) {

            for (int j = 0; j < width; j ++) {

                int px = j * tileSize;
                int py = i * tileSize;

                Tile myTile = gameMap.getTile(j, i);
                Terrain myTerrain = myTile.getTerrain();

                g.setColor(colorChoice(myTerrain));
                g.fillRect(px, py, tileSize, tileSize);

                //Gridlines
                g.setColor(Color.BLACK);
                g.drawRect(px, py, tileSize, tileSize);
            }

        }

    }

    private Color colorChoice(Terrain terrain) {

        switch (terrain) {

            case TUNDRA:
                return Color.WHITE;

            
            case DESERT:
                return Color.YELLOW;

            case PLAINS:

                return Color.GREEN;

            default:
                return Color.BLACK;

        }

    }


    //Returnables
    public int getPanelWidth() {
        return panelWidth;
    }

    public int getPanelHeight() {
        return panelHeight;
    }


}
