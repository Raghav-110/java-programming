import java.util.Scanner;
public class factorial_of_number {
  public static void main(String[]args) {
    /*Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number :");
    float n = sc.nextFloat();
    float fact = 1;
    while(n > 0){
        fact = fact*n;
        n--;
    }
    System.out.println("Factorial of the number is : " + fact);
  } 
}*/
 


int a = 0;
int b = 1;
int i = 1;
while(i <= 10){
    int c = a+b;
    a = b;
    b = c;
}
System.out.println("The fibonacci series is : " +a);

  }
}
