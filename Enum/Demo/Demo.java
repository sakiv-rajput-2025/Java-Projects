
enum Status {
    Running, Failed, Success, Pending;
}

public class Demo {
    public static void main(String[] args) {
        Status status = Status.Pending;
        if (status == Status.Pending) {
            System.out.println("Status is Pending");
        } else if (status == Status.Running) {
            System.out.println("Status is Running");
        } else if (status == Status.Failed) {
            System.out.println("Status is Failed");
        } else if (status == Status.Success) {
            System.out.println("Status is Success");
        }
    }
}