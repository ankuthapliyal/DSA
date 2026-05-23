
import java.util.Scanner;

public class Twodarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the rwo of array :-");
        // int row = sc.nextInt();
        
        // System.out.print("Enter the colunm of array :-");
        // int cols = sc.nextInt();
       
        // int numbers[][] = new int[row][cols]; 
        // //input
        // for(int i=0; i<row; i++)
        // {
        //     for(int j=0; j<cols; j++)
        //     {
        //         System.out.print("Enter the element of array:-");
        //         numbers[i][j] = sc.nextInt();
        //     }
        // }
        // //output

        // for(int i=0; i<row; i++)
        // {
        //     for(int j=0; j<cols; j++)
        //     {
        //        System.out.println(numbers[i][j]+" ");
        //     }
        //     System.out.println();
        // }

        /* element search */

        System.out.print("Enter the rwo of array :-");
        int row = sc.nextInt();
        
        System.out.print("Enter the colunm of array :-");
        int cols = sc.nextInt();
       
        int numbers[][] = new int[row][cols]; 
        //input
        for(int i=0; i<row; i++)
        {
            for(int j=0; j<cols; j++)
            {
                System.out.print("Enter the element of array:-");
                numbers[i][j] = sc.nextInt();
            }
        }
        //output
        System.out.print("Enter the found elements :- ");
        int x = sc.nextInt();
        for(int i=0; i<row; i++)
        {
            for(int j=0; j<cols; j++)
            {
               if(numbers[i][j] == x)
               {
                   System.out.println(x+" found at location(" + i + " ," + j + ")");
               }
            }
            System.out.println();
        }
        sc.close();
    }
}
