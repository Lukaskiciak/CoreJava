public class ArrayString {
    public static void main(String[] args) {
        String[] names = {"John", "Steven", "Lucy", "Mark", "Stacy"};
        System.out.println(names[4]);
        System.out.println(names[2]);

        // size of the array
        System.out.println(names.length);

        // print elements
        for(int i=0;i<names.length;i++) {
            System.out.println(names[i]);
        }
    }
}
