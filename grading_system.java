import java.util.Scanner;
public class grading_system{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enetr the marks of the student : ");
        float marks = sc.nextFloat();
        if(marks>=90 && marks <= 100){
            System.out.println("Grade : A");
        }
        else if (marks >= 75 && marks < 90){
            System.out.println("Grade : B");
        }
        else if (marks >= 50 && marks < 75){
            System.out.println("Grade : C");
        }
        else if (marks >= 33 && marks < 50){
            System.out.println("Grade : D");
        }
        else {
            System.out.println("You are fail : F");
        }

        }
        }
