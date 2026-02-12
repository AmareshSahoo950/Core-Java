public class Car {

    private int noOfDoors;

    public void repair(){
        Tyre t = new Tyre();
    }

    protected class Tyre {
        private String material;
        private double width;
        private double pressure;

        public void inflate(){
            noOfDoors = 4;
        }

    }
}