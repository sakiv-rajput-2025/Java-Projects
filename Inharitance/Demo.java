public class Demo{
    public static void main(String[] args) {
        veryAdvCalc calc = new veryAdvCalc();
        int a = 10;
        int b = 5;
        System.out.println("Addition: " + calc.add(a, b));
        System.out.println("Subtraction: " + calc.sub(a, b));
        System.out.println("Multiplication: " + calc.mul(a, b));
        System.out.println("Division: " + calc.div(a, b));
        System.out.println("Modulus: " + calc.mod(a, b));
        System.out.println("Power: " + calc.power(a, b));
    }
}