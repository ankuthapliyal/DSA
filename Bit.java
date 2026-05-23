
import java.util.Scanner;

public class Bit {
    public static void main(String[] args) {
        int n = 5;

        /* Get bit find 0 & 1 */  //AND

        // int pos = 2;
        // int bitmask = 1<<pos;
        
        // if((bitmask & n) == 0)  
        // {
        //      System.out.println("bit was zero");
        // }
        // else
        // {
        //     System.out.println("bit was one");
        // }
        
       /* Set bit 0 to 1 */  // OR

        // int pos = 1;
        // int bitmask = 1<<pos;
        
        // int number = bitmask | n;  
        // System.out.println(number);

        /* Clear bit 1 to 0 */  //AND WITH NOT
        
        // int pos = 2;
        // int bitmask = 1<<pos;
        // int notbitmask = ~(bitmask);

        // int number = notbitmask & n;
        // System.out.println(number);

        /*Update bit 0 to 1 & 1 to 0 */  //OR AND NOT

        Scanner sc  = new Scanner(System.in);
        System.out.print("Perform operation :-");
        int oper = sc.nextInt();
        // oper=1: set oper=0: clear
        int pos = 1;
        int bitmask = 1<<pos;
        
        if(oper == 1)
        {
            //set
            int number = bitmask | n;
            System.out.println(number);
        }
        else
        {
            //clear
            int newbitmask = ~(bitmask);
            int number = newbitmask & n;
            System.out.println(number);
            sc.close();
        }
    }
}
