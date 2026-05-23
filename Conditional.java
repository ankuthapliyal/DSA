
import java.util.Scanner;

public class Conditional {
    
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
      
    //   System.out.print("Enter the number:- ");
    //   int a = sc.nextInt();
    //   sc.close();

    //   if(a%2 ==0)
    //   {
    //       System.out.print("Even number ");
    //   }
    //   else
    //   {
    //        System.out.println("Odd number");
    //   }

    //   sc.close();

        //  System.out.print("Enter the first number:-");
        //  int x = sc.nextInt();

        //  System.out.print("Enter the second number:-");
        //  int y = sc.nextInt();

        //  sc.close();

        //  if(x==y)
        //  {
        //       System.out.println("Number is equal");
        //  }
        //  else if(x>y)
        //  {
        //       System.out.println("x  is greater");
        //  }
        //  else 
        //  {
        //       System.out.println("y is greater");
        //  }

        //  sc.close();
         System.out.print("Enter the case :-");
         int button = sc.nextInt();

        switch(button) {
            case 1 : System.out.println("Hello");  
            break;
            case 2 : System.out.println("Namaste");
            break;
            case 3 : System.out.println("Bonjour");
            break;
            default: System.out.println("Invalid Button");

            sc.close();
        }     
     }
}
