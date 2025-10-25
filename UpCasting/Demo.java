
class A{
    public void showA(){
        System.out.println("A");
    }
}

class B extends A{
    public void showB(){
        System.out.println("B");
    }
}

public class Demo {
    public static void main(String[] args) {
        A obj = (A) new B(); // Upcasting
        obj.showA(); // A

        B obj1 = (B) obj; // Downcasting
        obj1.showB(); // B
    }   
}
