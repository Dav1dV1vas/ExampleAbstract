package ec.edu.espoch.animal_kingdom;

public abstract class Animals {

    private String sounds;
    private String food;
    private String habitat;
    private String scientificName;

    public abstract String getScientificName();

    public abstract String getSound();

    public abstract String getFood();

    public abstract String getHabiat();

}