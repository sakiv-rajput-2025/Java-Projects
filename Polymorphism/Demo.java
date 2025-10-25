
class A{
    public void display() {
        System.out.println("class A");
    }
}
class B extends A{
    public void display() {
        System.out.println("class B");
    }
}
class C extends A{
    public void display() {
        System.out.println("class C");
    }
}

public class Demo {
    public static void main(String[] args) {
        A obj = new A();
        obj.display(); // Output: class A
        obj = new B();
        obj.display(); // Output: class B
        obj = new C();
        obj.display(); // Output: class C
    }
}
