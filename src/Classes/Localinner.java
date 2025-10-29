package Classes;

public class Localinner {
    void NetBank()//like if discount need only for  particular thing like for this option this class
    {
        class CashBack//method local inner Class
        {
            void payementMethod()
            {
                System.out.println("congrats...");
            }
        }
        CashBack ob = new CashBack();
        ob.payementMethod();
    }

    public static void main(String[] args) {
        Localinner obj = new Localinner();
        obj.NetBank();
    }

}
