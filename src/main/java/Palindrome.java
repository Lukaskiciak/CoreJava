public class Palindrome {
    public void pal(String n) {
        int j = n.length() - 1;
        boolean output = false;

        for(int i = 0; i < n.length(); i++) {
            if(n.charAt(i) == n.charAt(j)) {
                output = true;
                j--;
            } else {
                output = false;
            }
            i++;
        }
        System.out.println(output);
    }

    public static void main(String[] args) {
        Palindrome p = new Palindrome();
        p.pal("Java");
    }
}
