import java.util.Scanner;

public class LibraryAccessProject {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String username = "saeed afridi s";
        String password = "7777";

        System.out.println("===== LIBRARY ACCESS SYSTEM =====");

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (user.equals(username) && pass.equals(password)) {
            System.out.println("\nLogin Successful!");

            int choice;

            do {
                System.out.println("\n===== MENU =====");
                System.out.println("1. View Books");
                System.out.println("2. Issue Book");
                System.out.println("3. Return Book");
                System.out.println("4. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("\nAvailable Books:");
                        System.out.println("1. Java Programming");
                        System.out.println("2. Data Structures");
                        System.out.println("3. Python Basics");
                        break;

                    case 2:
                        System.out.print("Enter Book ID to Issue: ");
                        int issueId = sc.nextInt();
                        System.out.println("Book ID " + issueId + " Issued Successfully!");
                        break;

                    case 3:
                        System.out.print("Enter Book ID to Return: ");
                        int returnId = sc.nextInt();
                        System.out.println("Book ID " + returnId + " Returned Successfully!");
                        break;

                    case 4:
                        System.out.println("Thank You! Visit Again.");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 4);

        } else {
            System.out.println("Invalid Username or Password!");
        }

        sc.close();
    }
}