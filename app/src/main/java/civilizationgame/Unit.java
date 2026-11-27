package civilizationgame;

public class Unit {
    
    private Position position;

    private final UnitType unitType;

    
    //This one is final, it just tells you how many move points you have for max.
    private final int movePoints;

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

    public void changePosition(int xChange, int yChange) {

        Position newPos = new Position(position.x() + xChange, position.y() + yChange);
        position = newPos;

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

}
