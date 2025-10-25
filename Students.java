class Demo{
    int rollno;
    String name;
    int marks;
}

public class Students {
    public static void main(String[] args) {
        Demo d1 = new Demo();
        d1.rollno = 101;
        d1.name = "John";
        d1.marks = 90;

        Demo d2 = new Demo();
        d2.rollno = 102;
        d2.name = "Jane";
        d2.marks = 95;

        Demo d3 = new Demo();
        d3.rollno = 103;   
        d3.name = "Doe";
        d3.marks = 85;

        Demo[] Demo = new Demo[3];
        Demo[0] = d1;
        Demo[1] = d2;
        Demo[2] = d3;

        // System.out.println(d1.name + ":" + d1.marks);
        for ( int i = 0; i<Demo.length; i++){
            System.out.println("Roll No: " + Demo[i].rollno + ", Name: " + Demo[i].name + ", Marks: " + Demo[i].marks);
        }
    }
}
