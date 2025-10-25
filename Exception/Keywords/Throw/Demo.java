
public class Demo {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;

        try {
            j = 18 / i;
            if (j==0) 
                throw new ArithmeticException("Division by zero");
                
        } catch (ArithmeticException e) {
            j = 18/1;
            System.out.println("Default Output: " + e);
        } catch (Exception e) {
            System.out.println("Exception occurred" + e);
        } 
        System.out.println(j);
        System.out.println("End of program");
    }
}
