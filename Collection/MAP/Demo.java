import java.util.HashMap;
import java.util.Map;

public class Demo {
    public static void main(String[] args) {
        Map<String, Integer> students = new HashMap<String, Integer>();
        students.put("John", 85);
        students.put("Jane", 90);
        students.put("Tom", 78);
        students.put("Alice", 92);
        students.put("Bob", 88);
        students.put("Charlie", 95);
        students.put("David", 80);
        students.put("Eve", 87);
        students.put("Frank", 91);
        students.put("Grace", 89);
        students.put("Hannah", 84);

        System.out.println(students);
        System.out.println(students.get("Eve"));
        System.out.println(students.keySet());

        for (String name : students.keySet()) {
            System.out.println(name + " : " + students.get(name));
        }
    }
}
