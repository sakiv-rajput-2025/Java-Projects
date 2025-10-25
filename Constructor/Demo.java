
class Hanuman{
    int age;
    String name;
    public Hanuman() {
        age = 25;
        name = "Hanuman";
        System.out.println("Hanuman Constructor");
    }
    public Hanuman(int age, String name) {
        this.age = age;
        this.name = name;
        System.out.println("Hanuman Constructor with parameters");
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    
}

public class Demo {
    public static void main(String[] args) {
        Hanuman h1 = new Hanuman();
        System.out.println("Age: " + h1.getAge());
        System.out.println("Name: " + h1.getName());
        System.out.println("\n");

        Hanuman h2 = new Hanuman(30, "Hanumanji");
        System.out.println("Age: " + h2.getAge());
        System.out.println("Name: " + h2.getName());
    }
}
