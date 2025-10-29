package Classes;
class A 
{
//    Singleton obj = new Singleton();//error comes
}
public class Singleton {
    private static Singleton var;
    private Singleton()
    { 
    }
    //Method
    static Singleton getvar()
    {
        if(var ==null) {

            var = new Singleton();
        }
        return var;
    }
   public static void main(String[] args) {
    System.out.println(Singleton.getvar());
    System.out.println(Singleton.getvar());
    System.out.println(Singleton.getvar());
   }
}
