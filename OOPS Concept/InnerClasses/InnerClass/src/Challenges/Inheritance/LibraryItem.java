package Challenges.Inheritance;

public class LibraryItem {

    private String ItemID;
    private String title;
    private  String author;

    public void checkout(){
        System.out.println("Checkout");
    }

    public void returnItem(){
        System.out.println("returned.");
    }
}
