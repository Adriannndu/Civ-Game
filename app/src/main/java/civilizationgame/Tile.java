package civilizationgame;

public class Tile {
    
    private final Terrain terrain;

    //Constructer
    public Tile(Terrain terrain) {
        this.terrain = terrain;
    }
    
    //Get terrain type
    public Terrain getTerrain() {

        return terrain;
    }
}
