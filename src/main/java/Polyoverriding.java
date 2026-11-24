//Parent class
class Animal
{
    void sound()
    {
        System.out.println("Animal makes a sound");
    }
}

//Child class
class Dog extends Animal{
    void sound()
    {
        System.out.println("Dog barks");
    }
}

//Child class
class Cat extends Animal
{
    void sound()
    {
        System.out.println("Cat meows");
    }
}

public class Polyoverriding {
    public static void main(String[] args)
    {
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        Animal a3 = new Animal();
    }
}
