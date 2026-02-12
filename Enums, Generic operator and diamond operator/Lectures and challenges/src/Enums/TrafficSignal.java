package Enums;

public enum TrafficSignal {
    //Simple declaration of constants in enum.
    //RED, GREEN, YELLOW;


    RED("Stop"), GREEN("Go"), YELLOW("Slow down");

    private final String action;

    TrafficSignal(String action) {
        this.action = action;
    }
}
