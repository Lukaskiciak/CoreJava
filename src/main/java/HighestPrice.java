public class HighestPrice {
    double[] price = {45.55, 85.66, 85.25, 158.23, 44.56};
    double a = 0;

    public void hiPrice() {
        for(int i = 0; i < price.length; i++) {
            if(price[i] > a) {
                a = price[i];
            }
        }
        System.out.println(a);
    }

    public static void main(String[] args) {
        HighestPrice h = new HighestPrice();
        h.hiPrice();
    }
}
