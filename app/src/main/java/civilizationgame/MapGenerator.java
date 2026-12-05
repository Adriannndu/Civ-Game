package civilizationgame;
import java.util.Random;

public class MapGenerator {


    private Random rng;
    private final int mapWidth;
    private final int mapHeight;
    private final int gridWidth;
    private final int gridHeight;
    private final int scale;
    private final long seed;

    private double[][] noiseGrid;   // raw random values (coarse)
    private double[][] heightMap;   // smoothed values (one per tile)


    //for terrain features like hills, plains, wetlans adn etc ig
    private double[][] featureGrid;
    private double[][] featureMap;

    //temperature
    private double[][] tempGrid;
    private double[][] tempMap;



    public MapGenerator(int mapWidth, int mapHeight, int scale, long seed) {


        this.scale = scale;
        this.seed = seed;
        this.rng = generateSeed(seed);

        this.mapWidth = mapWidth;
        this.mapHeight = mapHeight;

        //the noise grid is coarser than the map: one grid point for every "scale" tiles
        this.gridWidth = (int) Math.ceil(mapWidth / (double) scale) + 2;
        this.gridHeight = (int) Math.ceil(mapHeight / (double) scale) + 2;


        //noise, so for tiles types of land, sea, mountain, desert etc.
        this.noiseGrid = generateNoiseGrid();
        this.heightMap = smoothMap(noiseGrid);

        //features, like hills and plains
        this.featureGrid = generateNoiseGrid();
        this.featureMap = smoothMap(featureGrid);

        this.tempGrid = generateNoiseGrid();
        this.tempMap = smoothMap(tempGrid);
    }

    public double[][] generateNoiseGrid() {

        double[][] grid = new double[gridHeight][gridWidth];

        for (int i = 0; i < gridHeight; i ++) {

            for (int j = 0; j < gridWidth; j ++) {

                grid[i][j] = rng.nextDouble();
            }

        }

        return grid;
    }

    private Random generateSeed(long seed) {

        Random rng = new Random(seed);

        return rng;

    }

    public double[][] smoothMap(double[][] grid) {
        double[][] smoothedMap = new double[mapHeight][mapWidth];

        for (int i = 0; i < mapHeight; i ++) {

            for (int j = 0; j < mapWidth; j ++) {

                //j is the column (x), i is the row (y)
                smoothedMap[i][j] = noise(j, i, grid);
            }

        }

        return smoothedMap;
    }

    private static double smooth(double t) {

        return 3 * (t * t) - 2 * (t * t * t);
    }

    private static double lerp(double a, double b, double w) {

        return a + w * (b - a);
    }

    public double noise(double x, double y, double[][] grid) {

        double ux = x * (1.0 / scale);
        double uy = y * (1.0 / scale);

        int x0 = (int) Math.floor(ux);
        int y0 = (int) Math.floor(uy);

        //These tell us how far the tile is between two noise grid points
        double tx = ux - x0;
        double ty = uy - y0;

        double wx = smooth(tx);
        double wy = smooth(ty);

        double top    = lerp(grid[y0][x0],     grid[y0][x0 + 1],     wx);
        double bottom = lerp(grid[y0 + 1][x0], grid[y0 + 1][x0 + 1], wx);

        return lerp(top, bottom, wy);
    }

    public double[][] getHeightMap() {
        return heightMap;
    }

    public double[][] getFeatureMap() {
        return featureMap;
    }

    public double[][] getTempMap(){
        return tempMap;
    }

    public void showHeightMap() {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < mapHeight; i ++) {

            for (int j = 0; j < mapWidth; j ++) {

                str.append(String.format("%.2f ", heightMap[i][j]));
            }
            str.append("\n");

        }

        System.out.println(str);
    }

    public long getSeed() {
        return seed;
    }

    public Random returnRng() {
        return rng;
    }


}