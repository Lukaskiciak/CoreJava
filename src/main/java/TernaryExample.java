public class TernaryExample {
    public static void main(String[] args) {
        int a = 30, b = 20;

        // ternary operator (? : )
        int res = (a>b) ? a:b;
        System.out.println(res);

        //assign value based on boolean expression

        boolean flag = false;
        String result = flag ? "True" : "False";
        System.out.println(result);

        // check for maximum number
        int n1 = 5, n2 = 78;
        int mnum = (n1 > n2) ? n1:n2;
        System.out.println(mnum);
    }
}


