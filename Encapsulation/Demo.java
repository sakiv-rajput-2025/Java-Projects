
class Human {
    private int age;
    private String name;
    public int getAge() {
        return age;
    }
    public String getName() {
        return name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setName(String name) {
        this.name = name;
    }

    
}

public class Demo {
    public static void main(String[] args) {
        Human h1 = new Human();
        h1.setAge(25);
        h1.setName("John Doe");
        // h1.age = 25;
        // h1.name = "John Doe";

        System.out.println("Name: " + h1.getName());
        System.out.println("Age: " + h1.getAge());
    }
}
