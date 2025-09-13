
// the first nine line is a field of a laptop

public class Laptop {
    private final Brand brand; //field
    private final Model model; //field

    private final String processor; //field
    private final int ram; //field
    private final int storage; //field
    private final String GPU; //field
    private final double screenSize; //field
    private final double price; //field

// the next lines form 15 to 27 are Constructors code. The constructor os private, so i cannot create a Laptop with new Laptop(...)
// Instead i must use the Builder

    private Laptop(Brand brand, Model model, String processor, int ram, int storage, String GPU, double screenSize, double price) {
        this.brand = brand;
        this.model = model;
        this.processor = processor;
        this.ram = ram;
        this.storage = storage;
        this.GPU = GPU;
        this.screenSize = screenSize;
        this.price = price;
    }

// the builder is anested static class inside Laptop
// it has the same fields as Laptop (but not final)
// each setter method (brand, ram, etc, ...)
    // Sets a field
    // Returns this (the builder itself) -> so i can chain methods

    public static class Builder {
        private Brand brand;
        private Model model;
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
            return new Laptop(brand, model, processor, ram, storage, GPU, screenSize, price);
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

