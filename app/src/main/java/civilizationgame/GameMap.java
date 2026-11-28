package civilizationgame;


public class GameMap {
    
    private final int length;
    private final int height;
    private final Tile[][] map;
    private MapGenerator mapGenerator;



    public GameMap(int length, int height, MapGenerator mapGenerator) {

        this.mapGenerator = mapGenerator;
        this.height = height;
        this.length = length;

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

        else if (map[newY][newX].getTerrain() == Terrain.WATER || map[newY][newX].getTerrain() == Terrain.MOUNTAIN) {
            return false;
        }

        return true;
        }




    public Tile getTile(int x, int y) {
        return map[y][x];
    }




    private Tile[][] generateMap(int length, int height) {
       //Generates the map

        int divisor = (int) height / 6;
        int desertDivisor = ((int) height / 12);
        int xMid = (int) length / 2;
        int yMid = (int) height / 2;

        double[][] heightMap = mapGenerator.getHeightMap();

        Tile[][] gameMap = new Tile[height][length];

        //Generates the map
        for (int j = 0; j < height; j ++) {

            //Row
            //Tile[] row = new Tile[length];

            //makes rows
            for (int i = 0; i < length; i ++) {

                double currentVal = heightMap[j][i];

                if (currentVal >= 0 && currentVal <= 0.5) {
                    gameMap[j][i] = new Tile(Terrain.WATER);
                }

                else if (currentVal > 0.5 && currentVal < 0.9) {
                    gameMap[j][i] = new Tile(Terrain.PLAINS);
                }

                else {
                    gameMap[j][i] = new Tile(Terrain.MOUNTAIN);
                }

            
            }
        }


        return gameMap;

    }


    public int getWidth() {
        return length;
    }

    public int getHeight() {
        return height;
    }



}
