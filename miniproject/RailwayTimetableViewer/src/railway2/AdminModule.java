package railway2;

import java.util.Scanner;

public class AdminModule {

    static Scanner sc = new Scanner(System.in);

    public static void adminMenu() {
        System.out.println("\n--- ADMIN MODULE ---");
        System.out.println("1. Add Train");
        System.out.println("2. Delete Train");
        System.out.println("3. View Trains");
        System.out.print("Enter choice: ");

        String choice = sc.nextLine();

        switch (choice) {
            case "1" -> addTrain();
            case "2" -> deleteTrain();
            case "3" -> viewTrains();
            default -> System.out.println("Invalid Choice");
        }
    }

    static void addTrain() {
        try {
            System.out.print("Train Number: ");
            int no = Integer.parseInt(sc.nextLine());

            System.out.print("Train Name: ");
            String name = sc.nextLine();

            System.out.print("Train Type (Passenger/Express): ");
            String type = sc.nextLine();

            System.out.print("Source Station: ");
            String src = sc.nextLine();

            System.out.print("Destination Station: ");
            String dest = sc.nextLine();

            System.out.print("Duration (hrs): ");
            int dur = Integer.parseInt(sc.nextLine());

            Train t = new Train(no, name, type, src, dest, dur);

            System.out.print("Ticket Price: ");
            int price = Integer.parseInt(sc.nextLine());
            t.addPrice(dest, price);

            RailwaySystem.trains.add(t);
            System.out.println("✅ Train Added Successfully");

        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input! Enter numbers correctly.");
        }
    }

    static void deleteTrain() {
        System.out.print("Enter Train Number: ");
        int no = Integer.parseInt(sc.nextLine());

        boolean removed = RailwaySystem.trains.removeIf(t -> t.trainNo == no);

        if (removed)
            System.out.println("✅ Train Deleted");
        else
            System.out.println("❌ Train Not Found");
    }

    static void viewTrains() {
        for (Train t : RailwaySystem.trains)
            t.display();
    }
}
