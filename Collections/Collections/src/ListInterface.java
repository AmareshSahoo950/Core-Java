import java.util.ArrayList;
import java.util.List;


//List has arrayList and LinkedList
public class ListInterface {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        List strList = new ArrayList();
        //Normal way of adding in a list.
        strList.add("Coding");
        strList.add("Repeat");

        System.out.println(strList.get(0));
        System.out.println(strList.get(1));

        //Adding  in a specific position
        strList.add(1, "Practise");

        //printing all the elements
        for (int i = 0; i < strList.size(); i++) {
            System.out.println(strList.get(i));
        }
//Removed Practise
        strList.remove(1);

        for (int i = 0; i < strList.size(); i++) {
            System.out.println(strList.get(i));
        }

        strList.set(1, "Working");

        for (int i = 0; i < strList.size(); i++) {
            System.out.println(strList.get(i));
        }

        System.out.println("________________________________");

        //List with Generics
        List<String> str = new ArrayList<>();

        str.add("Amaresh");
        str.add("Sahoo");
        for (String s : str) {
            System.out.print(s);
        }

        //Generics are used to specify the type of element that the developer is going to store.
        //It only exists during compile time.
        // But after the compilation is completed it is removed.
    }
}