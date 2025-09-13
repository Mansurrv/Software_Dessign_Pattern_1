public class Model {

    // Model represents a laptop model
    // Fields are private final, meaning once set in the constructor, they can't be changed -> immutable objects

    private final String type;
    private final int year;

    // a constructor that initializes the type
    // Since fields are final, you must assign them here

    public Model(String type, int year){
        this.type = type;
        this.year = year;
    }

    // Overrides toString() so when i print a Model it shows somethinf like
    // Aspire 2022
    // Something 2342

    @Override
    public String toString(){
        return type + " " +  year;
    }
}
