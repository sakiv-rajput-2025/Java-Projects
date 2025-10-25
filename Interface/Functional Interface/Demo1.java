
@FunctionalInterface
interface A {
    int add(int i, int j);
}

public class Demo1 {
    public static void main(String[] args) {
        A obj = (i, j) ->  i + j;
            
        System.out.println("Sum: " + obj.add(5, 10));
    }
}
