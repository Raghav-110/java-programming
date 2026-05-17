
import java.util.Scanner;
public class positive_value_without_sing{
public static void main(String[]args){
    Scanner sc =  new Scanner (System.in);
    System.out.println("Enter the value of numbers:");
    float numbers = sc.nextFloat();
    float  result = Math.abs(numbers);
    System.out.println("The positive value of the number is :" + result);

}    
}
