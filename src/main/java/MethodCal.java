public class MethodCal {
    // Addition method
    public void add(int a, int b) {
        System.out.println("Addition = " + (a+b));
    }

    // Subtraction method
    public void sub(int a, int b) {
        System.out.println("Subtraction = " + (a-b));
    }

    // Division
    public void div(int a, int b) {
        System.out.println("Division = " + (a/b));
    }

    // Multiplication
    public void mul(int a, int b) {
        System.out.println("Multiplication = " + (a*b));
    }

    public static void main(String[] args) {
        MethodCal cal = new MethodCal();
        int a=10;
        int b=20;

        cal.add(a, b);
        cal.sub(a, b);
        cal.div(a, b);
        cal.mul(a, b);
    }
}
