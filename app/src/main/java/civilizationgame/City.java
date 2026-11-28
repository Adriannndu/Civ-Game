package civilizationgame;

public class City {
    
    private final String cityName;
    private int population;
    private final Position position;

    public City (String cityName, int population, Position position) {

        this.cityName = cityName;
        this.population = population;
        this.position = position;
    }

    public void changePopulation(int x) {
        population += x;
    }

    //RETURNABLES

    public Position getPosition() {
        return position;
    }

    public String getCityName() {
        return cityName;
    }

    public int getCityPopulation() {
        return population;
    }


}
