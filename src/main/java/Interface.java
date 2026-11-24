interface Payment
{
    void pay();
}

class Creditcard implements Payment
{
    public void pay()
    {
        System.out.println("Payment made using credit card");
    }
}

class GooglePay implements Payment
{
    public void pay()
    {
        System.out.println("Payment made using Google Pay");
    }
}

public class Interface {
    public static void main(String[] args)
    {
        Creditcard c = new Creditcard();
        GooglePay g = new GooglePay();

        c.pay();
        g.pay();
    }
}
