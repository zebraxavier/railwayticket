package railway;

public class UserModule {

    public static void listAllTrains() {
        for (Train t : TrainManager.trains) {
            t.display();
            System.out.println("-------------------");
        }
    }

    public static void searchByTrainNumber(int number) {
        for (Train t : TrainManager.trains) {
            if (t.trainNumber == number) {
                t.display();
                return;
            }
        }
        System.out.println("Train not found!");
    }

    public static void searchByStation(String station) {
        for (Train t : TrainManager.trains) {
            if (t.stations.contains(station)) {
                System.out.println("Train Found:");
                t.display();
            }
        }
    }
}
