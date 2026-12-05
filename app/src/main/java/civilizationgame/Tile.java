package civilizationgame;

public class Tile {
    
    private Terrain terrain;

    private Feature feature;
    private Feature attribute; 

    //Constructer
    public Tile(Terrain terrain) {
        this.terrain = terrain;
    }

    public Tile(Terrain terrain, Feature feature, Feature attribute) {
        this.terrain = terrain;
        this.feature = Feature.PLAINS;
        this.attribute = Feature.HILLS;
    }
    
    public void changeTerrain(Terrain newTerrain) {
        terrain = newTerrain;
    }

    public void changeFeature(Feature newFeature) {
        feature = newFeature;
    }

    public void changeAttribute(Feature newAttribute) {
        attribute = newAttribute; 
    }

    //Get terrain type
    public Terrain getTerrain() {

        return terrain;
    }

    public Feature getFeater() {
        return feature;
    }

}
