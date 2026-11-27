package civilizationgame;

import java.util.ArrayList;

public class GameState {
    
    private ArrayList<Unit> units;
    private GameMap gameMap;

    public GameState(GameMap gameMap) {

        this.gameMap = gameMap;
        this.units = new ArrayList<>();
    }

    public void moveUnit(Unit unit, int dx, int dy) {

        Position oldPos = unit.getPosition();

        int newX = oldPos.x() + dx;
        int newY = oldPos.y() + dy;

        if (gameMap.validMove(unit, dx, dy)) {

            Position newPos = new Position(newX, newY);

            unit.setPosition(newPos);

        }

        else {
            System.out.println("Invalid Move");
        }
    }

    public void addUnit(Unit unit) {

        units.add(unit);
    }

    public ArrayList<Unit> getUnits() {
        return units;
    }

    public GameMap getGameMap() {

        return gameMap;

    }
}
