class Car extends Vehicle {

    @Override
    public void getSetGo() {
        System.out.println("Implementation completed.");
    }

    public static void main(String args[]) {
        System.out.println("2nd level child");
        Car BMW = new Car();
        BMW.getSetGo();
    }
}