public class SortedList {
    boolean b = false;

    public void isSortedAscending(double[] a) {
        for(int i=0;i< a.length - 1; i++) {
            if(a[i] < a[i + 1]) {
                b = true;
            } else {
                b = false;
                break;
            }
        }
        System.out.println(b);
    }

    public static void main(String[] args) {
        double[] prices = {65.25, 75.32, 32.56, 93.58, 115.25};
        SortedList s = new SortedList();
        s.isSortedAscending(prices);
    }
}
