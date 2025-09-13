
// The DataSets - is a class that acts like a container of sample laptops. Inside in this class i have methods like Appel(), Huawei()
//also Machcreator that each return a ready made laptop object

public class DataSets {
    public Laptop Apple(){
        return new Laptop.Builder()
                .brand(Brand.APPLE)
                .model(new Model("Macbook Pro", 2018))
                .processor("M1")
                .ram(8)
                .storage(512)
                .screenSize(14.4)
                .price(329000)
                .build();
    }

    public Laptop Huawei(){
        return new Laptop.Builder()
                .brand(Brand.Huawei)
                .model(new Model("Matebook", 2025))
                .processor("Intel Core i5")
                .ram(16)
                .storage(512)
                .screenSize(14.4)
                .price(298000)
                .build();
    }

    public Laptop Machcreator(){
        return new Laptop.Builder()
                .brand(Brand.Machcreator)
                .model(new Model("One i5", 2024))
                .processor("Intel Core i5")
                .ram(16)
                .storage(512)
                .screenSize(15.6)
                .price(224000)
                .build();
    }

}
