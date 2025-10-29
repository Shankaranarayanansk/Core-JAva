package Classes; 
class Bank
{
   static private int balance = 1000;
    void deposite(int amt)
    {
       balance += amt;
       System.out.println("Balance is "+balance);
    }

   
    static class GpayInnerClass {
      void trans(int amt)
      {
        balance -= amt;
        System.out.println("Balance is "+balance);
      }
        
    }
}
public class InnerClass { 
 public static void main(String[] args) { 
    Bank obj = new Bank(); 
    // Bank.GpayInnerClass obj1 = new Bank().new GpayInnerClass()
    Bank.GpayInnerClass obj1= new Bank.GpayInnerClass();
    // obj1.trans(400); 
    obj1.trans(200);
    obj.deposite(200); 
 }
}
