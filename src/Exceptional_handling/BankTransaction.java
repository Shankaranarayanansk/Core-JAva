package Exceptional_handling;
import java.util.*;
class LimitExceeded extends Exception
{
    LimitExceeded()
    {
        super("Withdraw Limit exceeded");
    }
}
public class BankTransaction {
   int bal = 8000;
   int limit = 100;
   void withdraw(int withdrawamt) throws LimitExceeded
   {
    if(withdrawamt>limit)
    {
       throw new LimitExceeded();
    }
    else
    {
       bal -= withdrawamt;
       System.out.println(withdrawamt + " withdrawn successfully");
       System.out.println("Remaining Balance: " + bal);
    }
   }
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    BankTransaction obj = new BankTransaction();

    System.out.print("Enter withdrawal amount: ");
    int withdraw = sc.nextInt();
    try {
        obj.withdraw(withdraw);
    } catch (LimitExceeded e) {
        System.out.println("Error "+ e.getMessage());
    }
   }
}
