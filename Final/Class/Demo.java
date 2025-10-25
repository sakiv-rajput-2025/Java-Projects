
final class A {
    public void showA() {
        System.out.println("class A");
    }
}
class B extends A {
    public void showB() {
        System.out.println("class B");
    }
}
public class Demo {
    public static void main(String[] args) {
        A obj = new A();
        obj.showA(); // Output: class A
        obj = new B();
        obj.showA(); // Output: class A
        // obj.showB(); // This will cause a compilation error because showB() is not defined in A
    }
}
