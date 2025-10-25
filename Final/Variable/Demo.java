

public class Demo {
    public static void main(String[] args) {
        final int num = 10; // final variable
        num = 20; 
        System.out.println("Value of num: " + num); // This will cause a compilation error
    }
}
