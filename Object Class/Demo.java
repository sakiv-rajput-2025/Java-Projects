
class Laptop {
    String brand;
    String model;

    public String toString() {
        return model + " by " + brand;
    }

    public boolean equals(Laptop that) {
        if (this.model.equals(that.model) && this.brand == that.brand) {
            return true;
        } else {
            return false;
        }
    }
}

public class Demo {
    public static void main(String[] args) {
        Laptop laptop1 = new Laptop();
        laptop1.brand = "Dell";
        laptop1.model = "XPS 13";

        Laptop laptop2 = new Laptop();
        laptop2.brand = "Dell";
        laptop2.model = "XPS 13";

        boolean result = laptop1.equals(laptop2);

        System.out.println(result); 
    }
}
