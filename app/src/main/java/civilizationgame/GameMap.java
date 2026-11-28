package civilizationgame;
import java.util.Random;


public class GameMap {
    
    private final int length;
    private final int height; 
    private final long seed;
    private final Random rng;
    private final Tile[][] map;



    public GameMap(int length, int height, long seed) {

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

    public boolean validMove(Unit unit, int dx, int dy) {

        Position currentPos = unit.getPosition();

        int newX = currentPos.x() + dx;
        int newY = currentPos.y() + dy;

        if (newX < 0 || newX > length-1) {

            return false;

        }

        else if (newY < 0 || newY > height) {

            return false;
        }

        return true;

    }



    public Tile getTile(int x, int y) {
        return map[y][x];
    }


    private Random generateSeed(long seed) {

        Random rng = new Random(seed);

        return rng;

    }

    private Tile[][] generateMap(int length, int height) {
       //Generates the map

        int divisor = (int) height / 6;
        int desertDivisor = ((int) height / 12);
        int xMid = (int) length / 2;
        int yMid = (int) height / 2;

        System.out.println(desertDivisor);

        Tile[][] gameMap = new Tile[height][length];

        //Generates the map
        for (int j = 0; j < height; j ++) {

            //Row
            Tile[] row = new Tile[length];

            //makes rows
            for (int i = 0; i < length; i ++) {
                
                //Any tiles that are in the bottom/top 1/6 are tundra, so we will defult to that first

                if (j < (divisor)  || j > height - divisor - 1) {
                    //The tile will be tundra if it is in the top 6th or bottom 6th of the world
                    row[i] = new Tile(Terrain.TUNDRA);
                } 
                // This is used to spread it out near the edges
                else if (j == (divisor)  || j == height - divisor - 1) {
                    Terrain[] choose = {Terrain.TUNDRA, Terrain.PLAINS};
                    row[i] = new Tile(choose[rng.nextInt(2)]);
                } //Terrain for the desert
                else if ((j >= yMid - desertDivisor) && (j <= yMid + desertDivisor)) {
                    row[i] = new Tile(Terrain.DESERT);
                }
                //Terrain for in between
                else if ((j == yMid - desertDivisor-1) || (j == yMid + desertDivisor+1)) {
                    Terrain[] choose = {Terrain.DESERT, Terrain.PLAINS};
                    row[i] = new Tile(choose[rng.nextInt(2)]);
                }
                //Everything else will be plains
                else {
                    row[i] = new Tile(Terrain.PLAINS);
                }


                // Terrain[] values = Terrain.values();

                // Terrain randomChoice = values[rng.nextInt(values.length)];
                
                //row[i] = new Tile(randomChoice);   
            }

            //Adds the row to the map
            gameMap[j] = row;
            System.out.println(j);
        }


        return gameMap;

    }

    public long getSeed() {
        return seed;
    }

    public int getWidth() {
        return length;
    }

    public int getHeight() {
        return height;
    }

    public Random getRng() {
        return rng;
    }


}
