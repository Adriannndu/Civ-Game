package civilizationgame;

import javax.swing.JPanel;
import java.awt.Dimension;

import java.awt.Graphics;
import java.awt.Color;

import java.util.ArrayList;
import java.util.List;

public class MapPanel extends JPanel {
    private final GameMap gameMap;
    private final int tileSize;
    private final int width;
    private final int height;
    private final int panelWidth;
    private final int panelHeight;

    final GameState gameState;

    public MapPanel(GameMap gameMap, int tileSize, GameState gameState) {
        this.gameMap = gameMap;
        this.tileSize = tileSize;
        this.width = gameMap.getWidth();
        this.height = gameMap.getHeight();
        this.panelWidth = width * tileSize;
        this.panelHeight = height * tileSize;
        this.gameState = gameState;

        setPreferredSize(new Dimension(panelWidth, panelHeight));
    }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            //draws the MAP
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

            //draws the UNITS on top of the map
            drawUnits(g, gameState.getUnits());
    }

    private void drawUnits(Graphics g, List<Unit> units) {
        int margin = tileSize / 4;
        int diameter = tileSize - 2 * margin;

        for (Unit unit : units) {
            Position pos = unit.getPosition();
            int px = pos.x() * tileSize + margin;
            int py = pos.y() * tileSize + margin;

            if (unit.getType() == UnitType.WARRIER) {
                g.setColor(Color.RED);
            }
            else {
                g.setColor(Color.PINK);
            }

            g.fillOval(px, py, diameter, diameter);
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
