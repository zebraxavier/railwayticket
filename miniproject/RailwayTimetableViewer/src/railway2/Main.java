package railway2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== RAILWAY TIMETABLE VIEWER ===");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            String ch = sc.nextLine();

            switch (ch) {
                case "1" -> AdminModule.adminMenu();
                case "2" -> UserModule.userMenu();
                case "3" -> {
                    System.out.println("Thank You!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid Choice");
            }
        }
    }
}
	