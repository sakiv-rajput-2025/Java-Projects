
class Mobile {
    static String brand;
    String model;
    int price;

    public void showDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: $" + price);
    }
    
    public static void show1() {
        System.out.println("Static Method");
    }
    public static void show2(Mobile obj) {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + obj.model);
        System.out.println("Price: $" + obj.price);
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
        System.out.println("\n");
        m2.showDetails();
        System.out.println("\n");
        
        Mobile.show1();
        System.out.println("\n");
        Mobile.show2(m1);
        System.out.println("\n");
        Mobile.show2(m2);
    }
}
