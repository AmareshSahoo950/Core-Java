public class InheritanceTest {

    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        vehicle.commute();

        TwoWheeler bike = new TwoWheeler();
        bike.commute();
        bike.balance();

        MotorCycle pulsar = new MotorCycle();
        pulsar.commute();
        pulsar.balance();
        pulsar.start();

    }
}
