import java.util.HashMap;
import java.util.Map;

public class MapInterface {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Amaresh", 99);
        map.put("Kapil", 97);
        map.put("Abhilash", 42);
        map.put("Bablu", 80);
        map.put("Ramesh", 75);
        map.put("Sohan", 39);

        System.out.println("Map : "+ map);

        //using size()
        System.out.println("size : " + map.size());

        //using get()
        System.out.println("Ramesh value : "+ map.get("Ramesh"));

        //using remove()
        System.out.println("Removed key Sohan : " + map.remove("Sohan"));
        System.out.println("revised size : " + map.size());

        //using containsKey()
        System.out.println("Is there anybody named Ramesh ? "+ map.containsKey("Ramesh"));
        System.out.println("Is there anybody named sohan ? "+ map.containsKey("Sohan"));

        //using keySet()
        System.out.println("Key set : "+map.keySet());
        System.out.println("Values : "+map.values());
        System.out.println("put() get() remove() size() containsKey() keySet() values()");
    }
}
