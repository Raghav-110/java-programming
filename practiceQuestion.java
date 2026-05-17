import java.util.Scanner;
public class practiceQuestion {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
 // Q1 -  take input from user and print the value of x if x is greter than 18 than print tha given condition and swich to next value 
       //  System.out.println("Enter The value of x :");
       // int age = sc.nextInt();
       /* 
        if (age >= 18){
            System.out.println("You are adult & you can drive &  you can vote");
        }
        else {
            System.out.println("You are note adult  & you can note drive the car & you can note vote");
        
//Q2 - take input from user and print even or odd value which value is even and which is odd 
    int x = sc.nextInt();
    if (x % 2 == 0 ){
        System.out.println("This is even number :");
    }
    else{
        System.out.println("This number is odd :");
    }
*/
//Q3 take input from user and print these statment first is if  (x == y ) and next is (x > y ) next (x<y)


System.out.println("prece the button:");
    int button = sc.nextInt();
   // System.out.println("Enter the value of y :");
   // int y = sc.nextInt();


   /*  if (x == y){
        System.out.println("X is equal to y ");
    }
    else if (x > y ){
        System.out.println("X is greater than y ");
    }
    else  if (x < y )
    System.out.println("The valu of x is less than y ");
    else  {
        System.out.println("The valu is not match these statment ");
    }
*/
switch (button){
    case 1 : System.out.println("Hello Raghav");
    break;
    case 2 : System.out.println("Good Bye Raghav");
    break;
    case 3 : System.out.println("where are you from ");
    break;
    case 4: System.out.println("Enter your info");
    break;
    default  : System.out.println("not match your information");
}
    

    }
}
