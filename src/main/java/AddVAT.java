public class AddVAT {
    public static void main(String[] args) {
        double grossPrice = 49.99;
        double vat = 0.20;
        double vatAmount = grossPrice * vat;
        double totalPrice = grossPrice + vatAmount;
        System.out.printf("Price with VAT: %.2f%n", totalPrice);
    }
}
