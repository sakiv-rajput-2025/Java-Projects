
class A {
    public void display() {
        System.out.println("Class A");
    }
}

public class Demo {
    public static void main(String[] args) {
        A obj = new A() {
            public void display() {
                System.out.println("Anonymous Inner Class");
            }
        };
        obj.display();

    }
}