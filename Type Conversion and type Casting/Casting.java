
public class Casting {
    public static void main(String[] args) {
        byte b = 125;
        int a = 12; 
        a = b;
        System.out.println(a);
        System.out.println(b);

        b = (byte)a;
        System.out.println(a);
        System.out.println(b);

    }
}
