import java.util.HashMap;
import java.util.Map;

public class Mapeg {
    public static void main(String[] args) {
        Map<Integer, String> stds = new HashMap<>();

        //Adding key value pairs
        stds.put(101, "John");
        stds.put(102, "Alice");
        stds.put(103, "Sam");

        //Print
        System.out.println(stds);

        //Getting the values using keys
        System.out.println(stds.get(102));

        //Remove
        System.out.println(stds.remove(102));
        System.out.println(stds);

        //Size
        System.out.println(stds.size());
    }
}
