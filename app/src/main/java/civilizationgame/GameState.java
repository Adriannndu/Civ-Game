package civilizationgame;

import java.util.ArrayList;

import javax.management.openmbean.ArrayType;

public class GameState {
    
    private ArrayList<Unit> units;
    private ArrayList<City> cities;

    private GameMap gameMap;
    private int turnNumber = 1;
    private int selectedUnitIndex = 1;

    public GameState(GameMap gameMap) {

        this.gameMap = gameMap;
        this.units = new ArrayList<>();
        this.cities = new ArrayList<>();
    }


    public void addCity(City city) {
        cities.add(city);
    }


    public void moveUnit(Unit unit, int dx, int dy) {

        Position oldPos = unit.getPosition();

        int newX = oldPos.x() + dx;
        int newY = oldPos.y() + dy;
        


        if (gameMap.validMove(unit, dx, dy) && unit.getMovePoints() > 0) {

            Position newPos = new Position(newX, newY);

            unit.setPosition(newPos);

            unit.changeMovePoints(-1);

        }

        else if (unit.getMovePoints() == 0) {
            System.out.println("Not enough movement left");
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

    public int getTurnCount() {

        return turnNumber;
    }

    public void endTurn() {
        
        for (Unit unit : units) {
            unit.resetMovePoints();
        }
        
        turnNumber ++;
    }
    public Unit getSelectedUnit() {
        if (units.size() > 0) {
            return units.get(selectedUnitIndex);
        }
        else{
            return null;
        }
    }


    public void selectNextUnit() {
        if (units.size() > 0) {

            selectedUnitIndex = (selectedUnitIndex + 1) % units.size();
        }
        else{
            return;
        }
    }

    public ArrayList<City> getCityList() {
        return cities;
    }
}
