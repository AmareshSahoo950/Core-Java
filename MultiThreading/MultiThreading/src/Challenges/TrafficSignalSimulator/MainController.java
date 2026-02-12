package Challenges.TrafficSignalSimulator;

public class MainController {
    public static void main(String[] args) throws InterruptedException {

        ChangingSignal red = new ChangingSignal(TrafficColors.RED);
        ChangingSignal yellow = new ChangingSignal(TrafficColors.YELLOW);
        ChangingSignal green = new ChangingSignal(TrafficColors.GREEN);


        red.start();
        System.out.print("STOP");
        red.join();

        yellow.start();
        System.out.print("READY");
        yellow.join();

        green.start();
        System.out.print("GO");

    }
}
