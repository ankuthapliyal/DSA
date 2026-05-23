
import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        //int marks[] = new int[5];
        // marks[0] = 78;
        // marks[1] = 80;
        // marks[2] = 95;
        // marks[3] = 85;
        // marks[4] = 90;
        // System.out.println(marks[0]);
        // System.out.println(marks[1]);
        // System.out.println(marks[2]);
        // System.out.println(marks[3]);
        // System.out.println(marks[4]);

        // int marks[] = {78,80,85,90,95};
        // for(int i=0; i<marks.length; i++)
        // {
        //     System.out.println(marks[i]);
        // }

        // for(int i=marks.length-1; i>=0; i--)
        // {
        //     System.out.println(marks[i]);
        // }

        // System.out.print("Enter the size of array:-");
        // int size = sc.nextInt();

        // int arr[] = new int[size];

        // //input
        // for(int i=0; i<size; i++)
        // {
        //     System.out.print("Enter the elemnts of array:-");
        //     arr[i] = sc.nextInt();

        // }
        // //output
        // for(int j=0; j<size; j++)
        // {
        //     System.out.println(arr[j]);
        // }
        // sc.close();

        /* search element array  */

         System.out.print("Enter the size of array:-");
        int size = sc.nextInt();

        int arr[] = new int[size];

        //input
        for(int i=0; i<size; i++)
        {
            System.out.print("Enter the elemnts of array:-");
            arr[i] = sc.nextInt();

        }
        
        System.out.print("Enter the found elements :- ");
        int x = sc.nextInt();
        //output
        for(int j=0; j<arr.length; j++)
        {
            if(arr[j] == x)
            {
                 System.out.println(x+ " found at index : "+ j);
            }
        }
        sc.close();
    }
}
