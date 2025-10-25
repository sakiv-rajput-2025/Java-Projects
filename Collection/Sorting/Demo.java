import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student {
    int age;
    String name;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }
}

public class Demo {
    public static void main(String[] args) {

        Comparator<Integer> com = new Comparator<Integer>() {
            public int compare(Integer i, Integer j) {
                if (i % 10 > j % 10)
                    return 1;
                else
                    return -1;
            }
        };

        Comparator<Student> stud = (i, j) -> i.age > j.age ? -1 : 1;

        List<Integer> nums = new ArrayList<>();
        nums.add(97);
        nums.add(61);
        nums.add(28);
        nums.add(75);

        Collections.sort(nums, com);
        System.out.println("Sorted List: " + nums);

        List<Student> students = new ArrayList<>();
        students.add(new Student(20, "John"));
        students.add(new Student(18, "Jane"));
        students.add(new Student(22, "Tom"));
        students.add(new Student(19, "Alice"));

        Collections.sort(students, stud);
        for (Student student : students) {
            System.out.println(student);
        }
        // System.out.println(students);

    }
}
