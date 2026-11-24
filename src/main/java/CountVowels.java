public class CountVowels {
    public void countVowels(String text) {
        char[] arr = {'a', 'e', 'i', 'o', 'u'};
        int counter = 0;
        int i = 0;
        while(i<=text.length() - 1) {
            for(int t=0;t< arr.length;t++) {
                if(text.charAt(i) == arr[t]) {
                    counter++;
                }
            }
            i++;
        }
        System.out.println(counter);
    }
    public static void main(String[] args) {
        CountVowels vow = new CountVowels();
        String text = "Selenium WebDriver";
        vow.countVowels(text);
    }
}
