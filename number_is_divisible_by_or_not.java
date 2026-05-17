import java.util.Scanner;
public class number_is_divisible_by_or_not{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the value of num1");
        int num1 = sc.nextInt();
        if  (num1 % 11 == 0 ){
            System.out.println("number is divisible by 11 :");
        }
        else if (num1 % 5 == 0 ){
            System.out.println("number is  divisible by  5: ");
        }
        else{
            System.out.println("Error");
        }
    }
}
    
