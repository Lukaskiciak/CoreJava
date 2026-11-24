public class Initials {
    public static void main(String[] args) {
        String name = "Ada Lovelace";
        char nameInitial = name.charAt(0);
        char surnameInitial = name.charAt(4);
        String initials = String.valueOf(nameInitial) + surnameInitial;
        System.out.println(initials);
    }
}
