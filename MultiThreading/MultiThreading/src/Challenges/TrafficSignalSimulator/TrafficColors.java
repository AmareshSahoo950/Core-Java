package Challenges.TrafficSignalSimulator;

public enum TrafficColors {

    RED(4000),
    YELLOW(2000),
    GREEN(4000);

    private final int onTimeInMillisec;

    public int getOnTimeInMillisec() {
        return onTimeInMillisec;
    }

    TrafficColors(int onTimeInMillisec) {
        this.onTimeInMillisec = onTimeInMillisec;
    }
}
