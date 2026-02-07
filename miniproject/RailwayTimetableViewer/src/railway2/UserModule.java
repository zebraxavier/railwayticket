package railway2;

import java.util.Scanner;

public class UserModule {

    static Scanner sc = new Scanner(System.in);

    public static void userMenu() {
        System.out.println("\n--- USER MODULE ---");
        System.out.println("1. List Trains");
        System.out.println("2. Search by Train Number");
        System.out.println("3. Search by Station");
        System.out.println("4. Ticket Price Viewer");
        System.out.println("5. Filter by Train Type");
        System.out.println("6. Summary");
        System.out.print("Enter choice: ");

        String ch = sc.nextLine();

        switch (ch) {
            case "1" -> listTrains();
            case "2" -> searchByNumber();
            case "3" -> searchByStation();
            case "4" -> ticketPrice();
            case "5" -> filterByType();
            case "6" -> summary();
            default -> System.out.println("Invalid Choice");
        }
    }

    static void listTrains() {
        RailwaySystem.trains.forEach(Train::display);
    }

    static void searchByNumber() {
        System.out.print("Train Number: ");
        int no = Integer.parseInt(sc.nextLine());

        for (Train t : RailwaySystem.trains)
            if (t.trainNo == no)
                t.display();
    }

    static void searchByStation() {
        System.out.print("Station Name: ");
        String st = sc.nextLine();

        for (Train t : RailwaySystem.trains)
            if (t.source.equalsIgnoreCase(st) ||
                t.destination.equalsIgnoreCase(st))
                t.display();
    }

    static void ticketPrice() {
        System.out.print("Train Number: ");
        int no = Integer.parseInt(sc.nextLine());

        System.out.print("Destination Station: ");
        String st = sc.nextLine().toLowerCase();

        boolean found = false;

        for (Train t : RailwaySystem.trains) {
            if (t.trainNo == no && t.ticketPrice.containsKey(st)) {
                System.out.println("💰 Ticket Price: ₹" + t.ticketPrice.get(st));
                found = true;
            }
        }

        if (!found)
            System.out.println("❌ Ticket Price Not Available");
    }

    static void filterByType() {
        System.out.print("Enter Train Type: ");
        String type = sc.nextLine();

        for (Train t : RailwaySystem.trains)
            if (t.trainType.equalsIgnoreCase(type))
                t.display();
    }

    static void summary() {
        System.out.println("Total Trains Available: " + RailwaySystem.trains.size());
    }
}
