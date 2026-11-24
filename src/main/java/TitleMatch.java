public class TitleMatch {
    public static void main(String[] args) {
        String title = " Swag Labs ";
        String newTitle = "swag labs";
        boolean match = newTitle.equalsIgnoreCase(title.trim());
        System.out.println(match);
    }
}
