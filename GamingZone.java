
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public class GamingZone {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Queue<String> customers = new LinkedList<>();
        int choice;
        do {
            System.out.println("\n===== GAMING ZONE MANAGEMENT =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Serve Next Customer");
            System.out.println("3. View Next Customer");
            System.out.println("4. Display Waiting Customers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Customer Name: ");
                    String name = input.nextLine();
                    customers.add(name);
                    System.out.println(
                        name + " added to waiting queue."
                    );
                    break;
                case 2:
                    if (customers.isEmpty()) {
                        System.out.println("No customers waiting!");
                    } else {
                        String served = customers.remove();

                        System.out.println(
                            served + " can now play!"
                        );
                    }
                    break;
                case 3:
                    if (customers.isEmpty()) {
                        System.out.println("Queue is empty!");
                    } else {
                        System.out.println(
                            "Next Customer: " + customers.peek()
                        );
                    }
                    break;
                case 4:
                    if (customers.isEmpty()) {
                        System.out.println("No waiting customers!");
                    } else {
                        System.out.println("Waiting Customers:");

                        for (String customer : customers) {
                            System.out.println(customer);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Gaming Zone!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
        input.close();
    }
}
