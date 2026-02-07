package railway;

public class DurationCalculator {

    public static void calculateDuration(Train t, String from, String to) {
        int start = t.stations.indexOf(from);
        int end = t.stations.indexOf(to);

        if (start == -1 || end == -1 || start >= end) {
            System.out.println("Invalid stations!");
            return;
        }

        String startTime = t.timings.get(start);
        String endTime = t.timings.get(end);

        int startMin = toMinutes(startTime);
        int endMin = toMinutes(endTime);

        int duration = endMin - startMin;

        System.out.println("Journey Duration: " + duration / 60 + " hrs "
                + duration % 60 + " mins");
    }

    private static int toMinutes(String time) {
        String[] parts = time.split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }
}
