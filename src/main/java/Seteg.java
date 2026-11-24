import java.util.HashSet;
import java.util.Set;

public class Seteg {
    public static void main(String[] args) {
        Set<Integer> empid = new HashSet<>();

        //Adding elements
        empid.add(101);
        empid.add(102);
        empid.add(103);
        empid.add(104);
        empid.add(101);

        //Print elements
        System.out.println(empid);

        //Check element, exact value not index
        System.out.println(empid.contains(103));

        //Delete/remove an element, exact value not index
        empid.remove(102);
        System.out.println(empid);

        //Size
        System.out.println(empid.size());
    }
}
