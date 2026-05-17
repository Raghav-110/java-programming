import java.util.Scanner;
public class elecracity_bill {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Elecracity unit :");
        int  units = sc.nextInt();
        double bill;
        if (units <= 100){
            bill  = units * 5;
        }
        else {
            bill = units * 8 ;

        }
        System.out.println("Your Electracity bill is :"  + bill);
    }
    
}


    

