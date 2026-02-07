package railway;
import java.util.*;

public class Train {
    int trainNumber;
    String trainName;
    List<String> stations;
    List<String> timings;

    public Train(int trainNumber, String trainName,
                 List<String> stations, List<String> timings) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.stations = stations;
        this.timings = timings;
    }

    public void display() {
        System.out.println("Train No: " + trainNumber);
        System.out.println("Train Name: " + trainName);
        for (int i = 0; i < stations.size(); i++) {
            System.out.println(stations.get(i) + " - " + timings.get(i));
        }
    }
}
