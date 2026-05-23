import java.util.*;
public class Loops {
    
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        //  int i;
        //  System.out.print("Enter the number:-");
        //  int a = sc.nextInt();
        //  sc.close();
        //  for( i=2;i<a;i++)
        //  {
        //     if(a%i==0)
        //     {
        //         System.out.print("is not prime");
        //         break;
        //     }
        //  }

        //  if(i==a)
        //  {
        //      System.out.print("is prime");
        //  }
        //  sc.close();

   //     int i,x;
   //     System.out.print("Enter the number:-");
   //     int n = sc.nextInt();
       
   //     for (i = 2; i <= n; i++)
   //     {
   //         for(x = 3;x < i; x++)
   //         {
   //            if(i % x == 0)
   //            {
   //               break;
   //            }
   //         }

   //         if(i==x)
   //        {
   //           System.out.println(i);
   //        }
   //   }

   /* factorial number */
   
   //     int i,x;
   //     x=1;
   //     System.out.print("Enter the number:-");
   //     int y = sc.nextInt();

   //     for(i=1; i<=y; i++)
   //     {
   //        x = x * i;
   //        x *= i;
   //     }

   //     System.out.print("Fcatorial of " + y + " is :- ");
   //     System.out.println(x);

   //     int i = 0;
   //     while(i < 11){
   //          System.out.println(i);
   //          i++;
   //     }

   //     int i = 0;
   //     do { 
   //           System.out.println(i);
   //           i++;
   //     } while (i < 11);
   
        /* Table print */

        System.out.print("Enter the number:-");
        int b = sc.nextInt();
        sc.close();

        for(int i=1; i<=10; i++)
        {
             //System.out.printf("%d * %d = %d\n",b,i,b*i);
             System.out.println(b*i);
        }
        sc.close();
     }
}
