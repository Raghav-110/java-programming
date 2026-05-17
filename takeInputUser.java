
import java.util.Scanner;
public class takeInputUser {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Age :");
        int age =  sc.nextInt();
        if (age>=18)
            System.out.println("You Are eligibal to vote :");

        else
        
            System.out.println("Your are not eligibal to vote :");
    }
    
}
