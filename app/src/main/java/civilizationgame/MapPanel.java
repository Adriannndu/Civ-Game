package civilizationgame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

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

        //Turn Counter
        // g.setColor(Color.BLACK);
        // g.drawString("Turn Count " + gameState.getTurnCount() + "!", 20, 20);
        
        //Draws the cities
        drawCity(g);

        drawOutlinedText(g, "Turn Count: " + gameState.getTurnCount(), 40, 20);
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
            
            //g.setColor(Color.BLACK);
            g.fillOval(px, py, diameter, diameter);

            //This one checks to make sure they are the same objects
            if (gameState.getSelectedUnit() == unit) {

                //Same unit, add another outline

                g.setColor(Color.CYAN);
                g.drawOval(px, py, diameter, diameter);

            }
        }
    }


    //draws a CITY
    private void drawCity(Graphics g) {


        for (City city : gameState.getCityList()) {
            
            int px = city.getPosition().x() * tileSize;
            int py = city.getPosition().y() * tileSize;

            g.setColor(Color.RED);
            g.fillRect(px, py, tileSize, tileSize);

            //Gridlines
            g.setColor(Color.BLACK);
            g.drawRect(px, py, tileSize, tileSize);

            //Outlined font
            drawOutlinedText(g, city.getCityName(), px + tileSize / 2, py + tileSize);
        }

    }

    //Outline text
    private void drawOutlinedText(Graphics g, String text, int cx, int cy) {
        g.setFont(new Font("Serif", Font.PLAIN, 13));
        FontMetrics fm = g.getFontMetrics();

        int x = cx - fm.stringWidth(text) / 2;
        int y = cy + (fm.getAscent() - fm.getDescent()) / 2;

        g.setColor(Color.BLACK);
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx != 0 || dy != 0) {
                    g.drawString(text, x + dx, y + dy);
                }
            }
        }

        g.setColor(Color.WHITE);
        g.drawString(text, x, y);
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

        //FOUND CITY
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_F, 0), "foundCity");


        //Adds movement
        ActionMap actionMap = getActionMap();
        actionMap.put("moveUp", makeMoveAction(0, -1));
        actionMap.put("moveDown", makeMoveAction(0, 1));
        actionMap.put("moveRight", makeMoveAction(1,0));
        actionMap.put("moveLeft", makeMoveAction(-1,0));

        actionMap.put("enter", makeNextTurn());

        actionMap.put("nextUnit", makeCycleUnit());

        actionMap.put("foundCity", makeFoundCity());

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

    private AbstractAction makeFoundCity() {

        return new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e){

                if (gameState.getSelectedUnit().getType() == UnitType.SETTLER) gameState.foundCity(gameState.getSelectedUnit());

            }
        };
    }


    //What color to paint the tiles

    private Color colorChoice(Terrain terrain) {

        switch (terrain) {

            case TUNDRA:
                return Color.WHITE;

            
            case DESERT:
                //return new Color(215, 236, 177);
                return Color.YELLOW;

            case GRASS:

                return new Color(232, 234, 134);

            case WATER:
                return Color.BLUE;

            case MOUNTAIN:
                return Color.GRAY;

            case WETLANDS:
                return new Color(94, 201, 123);

            case SAVANNAH:
                return new Color(191, 233, 73);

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
