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
        double[][] featureMap = mapGenerator.getFeatureMap();
        double[][] tempMap = mapGenerator.getTempMap();

        Tile[][] gameMap = new Tile[height][length];

        //Generates the map
        for (int j = 0; j < height; j ++) {

            //Row
            //Tile[] row = new Tile[length];

            //makes rows
            for (int i = 0; i < length; i ++) {

                double heightVal = heightMap[j][i];
                //sets the default terrain types
                if (heightVal >= 0 && heightVal <= 0.5) {
                    gameMap[j][i] = new Tile(Terrain.WATER);
                }

                else if (heightVal > 0.5 && heightVal < 0.9) {
                    gameMap[j][i] = new Tile(Terrain.GRASS);
                }

                else {
                    gameMap[j][i] = new Tile(Terrain.MOUNTAIN);
                }

                //This modifies the tiles that are grass for now
                if (gameMap[j][i].getTerrain() != Terrain.WATER) {

                    //This makes it water, so now we can start adding attributes

                    

                    if (heightVal <=0.55) {
                        gameMap[j][i].changeFeature(Feature.PLAINS);
                    }
                    else{
                        gameMap[j][i].changeFeature(Feature.HILLS);
                    }

                    //Adds temperature

                    double currentTemp = tempMap[j][i];

                    if (currentTemp < 0.3) {
                        gameMap[j][i].changeTerrain(Terrain.TUNDRA);
                    }
                    else if (currentTemp < 0.4) {
                        gameMap[j][i].changeTerrain(Terrain.SAVANNAH);
                    }
                    else if (currentTemp > 0.8) {
                        gameMap[j][i].changeTerrain(Terrain.DESERT);
                    }

                    //adds vegitation
                    double currentFeature = featureMap[j][i];
                    if (gameMap[j][i].getTerrain() != Terrain.TUNDRA) {

                        if (currentFeature > 4 || currentFeature < 0.5) {
                            gameMap[j][i].changeAttribute(Feature.FOREST);
                        }

                        else if (currentFeature < 0.75) {
                            gameMap[j][i].changeAttribute(Feature.RAINFOREST);
                        }

                        else if (currentFeature < 0.9) {
                            gameMap[j][i].changeAttribute(Feature.SHRUBLAND);
                        }
                        else {
                            gameMap[j][i].changeAttribute(Feature.MARSH);
                        }
                    }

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
