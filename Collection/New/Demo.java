import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4, 5, 6, 7, 8);

        nums.forEach(n -> System.out.println(n));

        int sum = 0;
        for (int n : nums) {
            if (n % 2 == 0) {
                n *= 2;
                sum += n;
            }
        }
        System.out.println(sum);
    }
}
