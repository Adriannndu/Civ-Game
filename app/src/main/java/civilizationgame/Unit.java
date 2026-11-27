package civilizationgame;

public class Unit {
    
    private Position position;

    private final UnitType unitType;
    
    //Points for movement, reset after every turn
    private int movePoints;

    public Unit(Position position, UnitType unitType) {

        this.position = position;
        this.unitType = unitType;

        if (unitType == UnitType.SCOUT) {
            movePoints = 3;
        }
        else {
            movePoints = 2;
        }
    }

    public void setPosition(Position pos) {

        position = pos;

    }

    public Position getPosition() {

        return position;
    }

    public UnitType getType() {
        return unitType;
    }

    public int getMovePoints() {
        return movePoints;
    }

    public void changeMovePoints(int dm) {
        movePoints += dm;

    }

    public void resetMovePoints() {

        if (unitType == UnitType.SCOUT) {
            movePoints = 3;
        }
        else {
            movePoints = 2;
        }

    }

}
