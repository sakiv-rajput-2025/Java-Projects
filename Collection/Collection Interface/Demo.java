import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Demo {
    public static void main(String[] args) {
        Collection<Integer> nums = new ArrayList<Integer>();
        nums.add(6);
        nums.add(7);
        nums.add(8);
        nums.add(9);

        for (int n : nums) {
            System.out.println(n);
        }
        System.out.println("--------------------------------------------------------------------------------");
        List<Integer> num = new ArrayList<Integer>();
        num.add(6);
        num.add(7);
        num.add(8);
        num.add(9);
        num.add(6);

        System.out.println(num.get(1));

        for (int n : num) {
            System.out.println(n);
        }
        
        System.out.println("--------------------------------------------------------------------------------");
        Set<Integer> n = new HashSet<Integer>();
        n.add(8);
        n.add(6);
        n.add(9);
        n.add(7);
        n.add(6);

        for (int m : n) {
            System.out.println(m);
        }
    }
}
