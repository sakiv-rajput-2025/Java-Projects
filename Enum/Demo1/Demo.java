
import java.util.Scanner;

enum Status {
    Running, Failed, Success, Pending;
}

public class Demo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the status (Running, Failed, Success, Pending): ");
        String input = scanner.nextLine();

        try {
            Status status = Status.valueOf(input); // Convert string to enum

            switch (status) {
                case Pending:
                    System.out.println("Status is Pending");
                    break;
                case Running:
                    System.out.println("Status is Running");
                    break;
                case Failed:
                    System.out.println("Status is Failed");
                    break;
                case Success:
                    System.out.println("Status is Success");
                    break;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status entered.");
        }

        scanner.close();
    }
}
