import java.util.Scanner;
public class Pass_fail {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the value of x : ");
        int pass = sc.nextInt();
        if (pass >= 33){
            System.out.println("You are pass");

        }
        else{
            System.out.println("You are fail ");
        }

    }

    
}
