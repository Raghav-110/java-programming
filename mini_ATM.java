import java.util.Scanner;
public class mini_ATM {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Mini ATM");
     
        System.out.println("1 check balance");
        System.out.println("2 deposit money");
   System.out.println("Enter your choice :");
   int choice = sc.nextInt();
   double balance  = 20000.00;
    switch (choice){
         case 1 :
              System.out.println("Your balance is : " + balance);
              break;
         case 2 :
              System.out.println("Enter the amount to deposit :");
              double amount = sc.nextDouble();
              balance += amount;
              System.out.println("Your new balance is : " + balance);
              break;
         default :
              System.out.println("Invalid choice");
    }
    }
}
