
// the first nine line is a field of a laptop

public class Laptop {
    private final Brand brand; //field
    private final Model model; //field

    private String processor; //field
    private int ram; //field
    private int storage; //field
    private String GPU; //field
    private double screenSize; //field
    private double price; //field

// the next lines form 15 to 27 are Constructors code. The constructor os private, so i cannot create a Laptop with new Laptop(...)
// Instead i must use the Builder

    private Laptop(Builder builder) {
        this.brand = builder.brand;
        this.model = builder.model;
        this.processor = builder.processor;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.GPU = builder.GPU;
        this.screenSize = builder.screenSize;
        this.price = builder.price;
    }

// the builder is anested static class inside Laptop
// it has the same fields as Laptop (but not final)
// each setter method (brand, ram, etc, ...)
    // Sets a field
    // Returns this (the builder itself) -> so i can chain methods

    public static class Builder {
        private final Brand brand;
        private final Model model;
        private String processor;
        private int ram;
        private int storage;
        private String GPU;
        private double screenSize;
        private double price;

        public Builder brand(Brand brand) {
            this.brand = brand;
            return this;
        }

        public Builder model(Model model) {
            this.model = model;
            return this;
        }

        public Builder processor(String processor) {
            this.processor = processor;
            return this;
        }

        public Builder ram(int ram) {
            this.ram = ram;
            return this;
        }

        public Builder storage(int storage) {
            this.storage = storage;
            return this;
        }

        public Builder screenSize(double screenSize) {
            this.screenSize = screenSize;
            return this;
        }

        public Builder price(double price) {
            this.price = price;
            return this;
        }

        public Laptop build() {
            return new Laptop(this)
        }
    }

//Overrides the default toString() so when i print a Laptop object, i get a human - readable description instead of a memory address

    @Override
    public String toString(){
        return "Laptop {brand = " + brand + ", model = " + model +
                ", processor = " + processor + ", ram = " + ram +
                ", storage = " + storage + ", screen_size = " +  screenSize +
                ", price = " + price + "}";
    }
}

