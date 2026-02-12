public class Car {

    private static int noOfDoors;

    public void repair(){
        Tyre t = new Tyre();
    }

    protected static class Tyre {
        private String material;
        private double width;
        private double pressure;

        public void inflate(){
            noOfDoors = 4;
        }

    }
}