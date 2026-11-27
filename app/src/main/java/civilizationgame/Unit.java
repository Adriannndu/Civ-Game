package civilizationgame;

public class Unit {
    
    private Position position;

    private final UnitType unitType;

    public Unit(Position position, UnitType unitType) {

        this.position = position;
        this.unitType = unitType;

    }

    public Position getPosition() {

        return position;
    }

    public UnitType getType() {
        return unitType;
    }

}
