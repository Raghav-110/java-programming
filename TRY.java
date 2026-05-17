import java.util.Scanner;
public class TRY {
    public static void main (String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enetr the first value :");
        int a = sc.nextInt();
        System.out.println("Enter the second value :");
        int b  = sc.nextInt();
        if (a % 3 == 0 ){
            System.out.println("The value of divided by 3 ");
        }
        else  if (b % 5 ==0){
            System.out.println("The value of divided by 5 ");
        }
        else if (a % 3 == 0 && b % 5 == 0 ){
            System.out.println("The value of divided by both :");
        }
        else {
            System.out.println("The value is not divided by both :");
        }
        }
    }
    

