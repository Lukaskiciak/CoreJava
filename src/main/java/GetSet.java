class Students {
    private String name;
    private int age;

    //Setter for name
    void setName(String n) {
        name = n;
    }

    //Getter for name
    String getName() {
        return name;
    }

    //Setter for age
    void setAge(int a) {
        age = a;
    }

    //Getter for age
    int getAge() {
        return age;
    }
}

public class GetSet {
    public static void main(String[] args) {
        Students s1 = new Students();

        //Setting values
        s1.setName("ABC");
        s1.setAge(22);

        //Getting values
        System.out.println(s1.getName());
        System.out.println(s1.getAge());
    }
}
