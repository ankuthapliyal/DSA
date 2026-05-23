
import java.util.Scanner;

public class Hello
{
    public static void main(String[] args)
    {
        
        // System.out.print("The sum of three number is:- ");
        // int a = 10;
        // int b = 20;
        // int c = 30;
        // int sum = a+b+c;
        // System.out.println(sum);
        //System.out.print("Hello Anku\n");

        /* taking input */
       System.out.println("Taking input from the user");
       
       Scanner n = new Scanner(System.in);
       
       System.out.print("Enter the first number :-");
       int a = n.nextInt();
       
       System.out.print("Enter the second number:-");
       int b = n.nextInt();

       n.close();
       
       int sum = a + b;
       
       System.out.print("The sum of two number is :-");
       System.out.println(sum);

       n.close();
    }
}