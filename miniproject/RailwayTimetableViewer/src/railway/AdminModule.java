package railway;

import java.util.*;

public class AdminModule {

    public static void addTrain() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Train Number: ");
        int number = sc.nextInt();
        sc.nextLine();

        System.out.print("Train Name: ");
        String name = sc.nextLine();

        List<String> stations = new ArrayList<>();
        List<String> timings = new ArrayList<>();

        System.out.print("Number of Stations: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Station Name: ");
            stations.add(sc.nextLine());
            System.out.print("Arrival Time (HH:MM): ");
            timings.add(sc.nextLine());
        }

        TrainManager.trains.add(new Train(number, name, stations, timings));
        System.out.println("Train added successfully!");
    }

    public static void deleteTrain(int trainNo) {
        TrainManager.trains.removeIf(t -> t.trainNumber == trainNo);
        System.out.println("Train deleted successfully!");
    }
}
