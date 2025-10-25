

class Calc{
    public final int add(int a, int b) {
        return a + b;
    }
}

class B extends Calc {
    // This will cause a compilation error because we cannot override a final method
    public int add(int a, int b) {
        return a + b + 10;
    }
}

public class Demo {
    public static void main(String[] args) {
        final int num = 10; // final variable
        num = 20; 
        System.out.println("Value of num: " + num); // This will cause a compilation error
    }
}
