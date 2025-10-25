
abstract class A {
    public abstract void display();
}

public class Demo {
    public static void main(String[] args) {
        A obj = new A(){
            public void display() {
                System.out.println("Class A");
            }
        };
        obj.display();

    }
}