
@FunctionalInterface
interface A {
    void show(int i);
    // void display();
}

public class Demo {
    public static void main(String[] args) {
        A a = i -> System.out.println("Hello " + i);
        a.show(5);
    }
}
