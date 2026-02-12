public class ForEachLoop {
    public static void main(String[] args) {
        String[] names = new String[]{
                "Ram", "Shyam", "Mohan", "Sohan", "Geeta"
        };

        //Another way of creating a String array is -
        String[] name2 = new String[3];
        name2[0] = "Ram";
        name2[1] = "Rohan";
        name2[2] = "Rakesh";

        for (String name : names){
            System.out.print(name+", ");
            if (name.equals("Shyam")) {
//                break;
            }
        }
    }
}
