package railway2;

import java.util.ArrayList;

public class RailwaySystem {
    static ArrayList<Train> trains = new ArrayList<>();

    static {
        Train t1 = new Train(101, "Chennai Express", "Express",
                "Chennai", "Bangalore", 6);
        t1.addPrice("bangalore", 450);

        Train t2 = new Train(102, "Madurai Passenger", "Passenger",
                "Madurai", "Trichy", 4);
        t2.addPrice("trichy", 150);

        trains.add(t1);
        trains.add(t2);
    }
}
