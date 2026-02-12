package Challenges.TrafficSignalSimulator;

public class ChangingSignal extends Thread {

    private TrafficColors trafficSignal;

    ChangingSignal(TrafficColors trafficSignal) {
        this.trafficSignal = trafficSignal;
    }

    @Override
    public void run() {
        try {
            System.out.printf(" %s\n", trafficSignal);
            sleep(trafficSignal.getOnTimeInMillisec());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


}
