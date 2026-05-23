import java.util.Scanner;

public class Function { 

//     public static int calcuater(int a, int b){
//       //int sum = a+b;
//      // return sum;
//      return a*b;
//     }
//     public static void main(String[] args) {
//       Scanner sc = new Scanner(System.in);

//       System.out.print("Enter the first number:-");
//       int a = sc.nextInt();

//       System.out.print("Enter the second number:-");
//       int b = sc.nextInt();
//       sc.close();
      
//      // int sum = calcuatesum(a, b);
//      // System.out.print("Sum of tow number is:-"+sum);
      
//      System.out.print("Product of tow number is:-"+calcuater(a, b));
//       sc.close();
//     }

    /* Factorial using function */

    public static int Factorial(int n) {
      if(n<0)
      {
          System.out.println("Invalid Number");
      }
      int x=1; 
      for(int i=1; i<=n; i++)
      {
           x=x*i;
      }
      // System.out.print(x);
      return x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      System.out.print("Enter the number:-");
      int n = sc.nextInt();
      sc.close();
      System.out.println("Factorial of " + n + " is:-"+Factorial(n));
      sc.close();
    }
}
