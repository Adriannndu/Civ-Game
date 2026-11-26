package civilizationgame;
import java.util.Random;


public class Map {
    
    private final int length;
    private final int height; 
    private final long seed;
    private final Random rng;
    private final Tile[][] map;



    public Map(int length, int height, long seed) {

        this.height = height;
        this.length = length;
        this.seed = seed;
        this.rng = generateSeed(seed);
        this.map = generateMap(length, height);

    }

    public String showMap() {
        String str = "";

        for (int i = 0; i < height; i ++) {
            
            for (int j = 0; j < length; j ++) {

                str += map[i][j].getTerrain() + " ";

            }
            str += "\n";
        }

        return str;

    }

    private Random generateSeed(long seed) {

        Random rng = new Random(seed);

        return rng;

    }

    private Tile[][] generateMap(int length, int height) {
       
        Tile[][] gameMap = new Tile[height][length];

        //Generates the map
        for (int j = 0; j < height; j ++) {

            //Row
            Tile[] row = new Tile[length];

            //makes rows
            for (int i = 0; i < length; i ++) {
                
                Terrain[] values = Terrain.values();

                Terrain randomChoice = values[rng.nextInt(values.length)];
                
                row[i] = new Tile(randomChoice);
            }

            //Adds the row to the map
            gameMap[j] = row;
        }


        return gameMap;

    }

    public long getSeed() {
        return seed;
    }

    public int[] getDimensions() {
        int[] a = {length, height};
        return a;
    }

    


}
