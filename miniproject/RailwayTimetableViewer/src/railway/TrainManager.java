package railway;

import java.util.*;

public class TrainManager {
    static List<Train> trains = new ArrayList<>();

    // Hardcoded Trains
    static {
        trains.add(new Train(
            12627, "Karnataka Express",
            Arrays.asList("Bangalore", "Guntakal", "Nagpur", "Delhi"),
            Arrays.asList("06:00", "10:30", "18:00", "07:00")
        ));

        trains.add(new Train(
            12007, "Shatabdi Express",
            Arrays.asList("Chennai", "Vellore", "Bangalore"),
            Arrays.asList("05:50", "08:10", "10:45")
        ));
    }
}
