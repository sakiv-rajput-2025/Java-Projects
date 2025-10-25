class Mobile{
    static String brand;
    String model;
    int price;

    public void showDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: $" + price);
    }
}

public class Demo {
    public static void main(String[] args) {
        Mobile m1 = new Mobile();
        m1.brand = "Samsung";
        m1.model = "Galaxy S21";
        m1.price = 799;

        Mobile m2 = new Mobile();
        m2.brand = "Apple";
        m2.model = "iPhone 13";
        m2.price = 999;

        m1.brand = "Samsung Electronics"; 

        m1.showDetails();
        m2.showDetails();
    }
}
