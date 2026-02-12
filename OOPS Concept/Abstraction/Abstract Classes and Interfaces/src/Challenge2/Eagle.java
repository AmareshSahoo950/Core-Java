package Challenge2;

public class Eagle extends Bird{
    Eagle(){
        super("Eagle");
    }
    @Override
    public void fly() {
        System.out.println("Flying.");
    }
}
