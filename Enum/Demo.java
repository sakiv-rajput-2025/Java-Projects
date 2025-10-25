
enum Status{
    Running, Failed, Success, Pending;
}
public class Demo {
    public static void main(String[] args) {
        int i = 5;
        Status s = Status.Running;
        System.out.println(s);

        Status[] ss = Status.values();
        for (Status status : ss) {
            System.out.println(status + " : " + status.ordinal());
        }
    }
}
