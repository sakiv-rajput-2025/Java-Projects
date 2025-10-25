
class A extends Object {
    public A() {
        System.out.println("A Constructor");
    }

    public A(int n) {
        System.out.println("Num A :" + n);
    }
}

class B extends A {
    public B() {
        System.out.println("B Constructor");
    }

    public B(int n) {
        this();
        System.out.println("Num B :" + n);
    }
}

public class Demo {
    public static void main(String[] args) {
        B b = new B(5);
    }
}
