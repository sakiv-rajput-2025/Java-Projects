
interface A{

    int age = 10;
    String area = "Mumbai";

    void display();
    void Config();
}

interface X{
    void show();
}

class B implements A,X{
    public void display(){
        System.out.println("Class B");
    }
    public void Config(){
        System.out.println("Configuring Class B");
    }
    public void show(){
        System.out.println("Showing Class B");
    }
}

public class Demo {
    public static void main(String[] args) {
        A obj = new B();
        obj.display();
        obj.Config();

        X obj1 = new B();
        obj1.show();


        // A.age = 20;

        System.out.println("Age: " + A.age);
        System.out.println("Area: " + A.area);
    }
}
