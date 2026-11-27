package civilizationgame;

import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

import java.awt.Dimension;

import java.awt.Graphics;
import java.awt.Color;

import java.util.ArrayList;
import java.util.List;


import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;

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
        
        setUpKeys();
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

        g.drawString("Turn Count " + gameState.getTurnCount() + "!", 20, 20);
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

            //This one checks to make sure they are the same objects
            if (gameState.getSelectedUnit() == unit) {

                //Same unit, add another outline

                g.setColor(Color.CYAN);
                g.drawOval(px, py, diameter, diameter);

            }
        }
    }

    
    //Sets up keybinds
    private void setUpKeys() {
    InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);

        //ARROW Keys
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0), "moveUp");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0), "moveDown");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "moveLeft");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "moveRight");

        //WASD
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0), "moveUp");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0), "moveDown");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_A, 0), "moveLeft");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_D, 0), "moveRight");


        //TURNS
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "enter");

        //NEXT UNIT
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_N, 0), "nextUnit");


        //Adds movement
        ActionMap actionMap = getActionMap();
        actionMap.put("moveUp", makeMoveAction(0, -1));
        actionMap.put("moveDown", makeMoveAction(0, 1));
        actionMap.put("moveRight", makeMoveAction(1,0));
        actionMap.put("moveLeft", makeMoveAction(-1,0));

        actionMap.put("enter", makeNextTurn());

        actionMap.put("nextUnit", makeCycleUnit());

    }


    //For movement
    private AbstractAction makeMoveAction(int dx, int dy) {
        return new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {

                //gameState.moveUnit(gameState.getUnits().get(0), dx, dy);
                
                gameState.moveUnit(gameState.getSelectedUnit(), dx, dy);
                repaint();

            }
        };
    }


    //For turns
    private AbstractAction makeNextTurn() {

        return new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e){

                gameState.endTurn();
                repaint();

            }
        };
    }

    private AbstractAction makeCycleUnit() {

        return new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e){

                gameState.selectNextUnit();
                repaint();

            }
        };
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
