package railway2;

import java.util.HashMap;
import java.util.Map;

public class Train {
    int trainNo;
    String trainName;
    String trainType;
    String source;
    String destination;
    int duration;
    Map<String, Integer> ticketPrice = new HashMap<>();

    public Train(int trainNo, String trainName, String trainType,
                 String source, String destination, int duration) {
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.trainType = trainType;
        this.source = source;
        this.destination = destination;
        this.duration = duration;
    }

    public void addPrice(String station, int price) {
        ticketPrice.put(station.toLowerCase(), price);
    }

    public void display() {
        System.out.println(trainNo + " | " + trainName + " | " + trainType +
                " | " + source + " -> " + destination +
                " | " + duration + " hrs");
    }
}
