import java.util.Scanner;

public class Valid_invalid_user {
   
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the username :");
        String username = sc.nextLine();
         System.out.println("Enter the pasword :");
        String password = sc.nextLine();
       
        /*if (username.equals("bhole") && password.equals("bhole157") ){
            System.out.println("You are a valid user : ");
        }
         else {
        System.out.println("invalid user and password : ");
    }*/
   if  (username.equals("Raghav singh")){
       if (password.equals("bhole1111"))
        System.out.println("You are a valid user :")};
       
       else{
        System.out.println("invalid password & username :");
       }
   }
    }

