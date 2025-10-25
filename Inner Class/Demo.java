
class A {
    int age;

    public void showA() {
        System.out.println("A");
    }

    class B {
        public void config() {
            System.out.println("B");
        }
    }
}

public class Demo {
    public static void main(String[] args) {
        A obj = new A();
        obj.age = 10;
        System.out.println(obj.age);
        obj.showA();

        A.B obj1 = obj.new B();
        obj1.config();
    }
}
