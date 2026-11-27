package civilizationgame;

import java.util.ArrayList;

public class GameState {
    
    private ArrayList<Unit> units;

    public GameState(ArrayList<Unit> units) {

        this.units = units;
    }

    public void addUnit(Unit unit) {

        units.add(unit);
    }

    public ArrayList<Unit> getUnits() {
        return units;
    }
}
