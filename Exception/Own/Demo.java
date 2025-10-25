
class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}

public class Demo {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;

        try {
            j = 18 / i;
            if (j == 0)
                throw new MyException("Division by zero");

        } catch (MyException e) {
            j = 18 / 1;
            System.out.println("Default Output: " + e);
        } catch (Exception e) {
            System.out.println("Exception occurred" + e);
        }
        System.out.println(j);
        System.out.println("End of program");
    }
}
