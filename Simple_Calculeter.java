import java.util.Scanner;
public class Simple_Calculeter {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the value of x : ");
        float x = sc.nextFloat();
        System.out.println("Enter the value of y :");
        float y  = sc.nextFloat();
       System.out.println("Choice");
        System.out.println(" 1 : + Addition");
        System.out.println(" 2 : - Subtraction");
        System.out.println(" 3: / Division");
        System.out.println(" 4: * Multiplication");
        System.out.println(" 5 : % Modulo");
      
     /* 12int Choice = sc.nextInt();
        switch (Choice){
            case  1 : System.out.println("Addition = " +(x+y));
            break;
            case 2 : System.out.println("Subtraction = " + (x-y));
            break;
            case 3 : System.out.println("Multiplication = " + (x*y));
            break;
            case  4 : System.out.println("division = " + (x/y));
            break;
            case 5 : System.out.println("modulo = " + (x%y));
            break;
            default : System.out.println("You choice wrong opreter : ");
*/  

   int choice =  sc.nextInt();
   if (choice == 1){
    System.out.println(x+y);
   }
   else if (choice == 2 ){
    System.out.println(x-y);
   }
   else if (choice == 3 ){
    System.out.println(x/y);
   }
   else if (choice == 4 ){
    System.out.println(x*y);
   }
   else
   {
    System.out.println("invalid choice");
   }
    }
    }

