public class Main {
    public static void main(String[] args) {
        DataSets ds = new DataSets(); //Create DataSets

        // I fetch 3 laptops from my predifined DataSets class
        // Each one is already built using the Builder pattern inside DataSets

        Laptop macbook = ds.Apple();
        Laptop huawei = ds.Huawei();
        Laptop machcreator = ds.Machcreator();

        // Prints their details thanks to the toString() method in laptop

        System.out.println(macbook);
        System.out.println(huawei);
        System.out.println(machcreator);

        // Creates an Aser, hp, microsoft manually using the Builder

        Laptop aser = new Laptop.Builder()
                .brand(Brand.Acer)
                .model(new Model("Aspire", 2022))
                .processor("Intel Core Celeron")
                .ram(8)
                .storage(256)
                .screenSize(14.4)
                .price(235000)
                .build();

        Laptop hp = new Laptop.Builder()
                .brand(Brand.HP)
                .model(new Model("EliteBook", 2023))
                .processor("Intel Core i7")
                .ram(16)
                .storage(1024)
                .screenSize(16.5)
                .price(426000)
                .build();

        Laptop microsoft = new Laptop.Builder()
                .brand(Brand.Microsoft)
                .model(new Model("Surface Laptop", 2025))
                .processor("Intel Core i9")
                .ram(32)
                .storage(2048)
                .screenSize(14.4)
                .price(1243000)
                .build();

        // Prints the custom builds laptop

        System.out.println(microsoft);
        System.out.println(aser);
        System.out.println(hp);
    }
}