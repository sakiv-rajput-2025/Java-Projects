

class A{
    public void display(){
        System.out.println("Class A");
    }
}
class B extends A{
    public void display(){
        System.out.println("Class B");
    }
}


public class Demo {
    public static void main(String[] args) {
        B obj = new B();
        obj.display(); // This will call the display method of class B
        A obj2 = new A();
        obj2.display(); // This will call the display method of class A
    }
}
