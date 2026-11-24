class Rectangle {
    int length;
    int width;

    void calculate() {
        int area = length * width;
        System.out.println("Area is: " + area);
    }
}



public class MathOperation {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        r1.length = 43;
        r1.width = 324;

        Rectangle r2 = new Rectangle();
        r2.length = 43;
        r2.width = 66;

        r1.calculate();
        r2.calculate();
    }
}
