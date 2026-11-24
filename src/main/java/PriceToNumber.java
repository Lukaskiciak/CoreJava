public class PriceToNumber {
    public static void main(String[] args) {
        String price = "£1,249.50";
        String removeSign = price.substring(1, 9);
        String number = removeSign.replace(",", "");
        double newPrice = Double.parseDouble(number);
        System.out.println(newPrice);
    }
}
