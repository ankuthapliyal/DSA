  /* Butterfly pattern */

public class Advancedpattern {
    public static void main(String[] args) {
        
        // int n=5;

        // //upper half

        // for(int i=1; i<=n; i++)
        // {
        //     //1st part

        //     for(int j=1; j<=i; j++)
        //     {
        //         System.out.print("*");
        //     }
             
        //     //spaces
        //     int spaces = 2*(n-i);
        //     for(int x=1; x<=spaces; x++)
        //     {
        //          System.out.print(" ");
        //     }
            
        //     //2nd part
        //      for(int j=1; j<=i; j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // //Lower half

        //  for(int i=n; i>=1; i--)
        // {
        //     //1st part

        //     for(int j=1; j<=i; j++)
        //     {
        //         System.out.print("*");
        //     }
             
        //     //spaces
        //     int spaces = 2*(n-i);
        //     for(int x=1; x<=spaces; x++)
        //     {
        //          System.out.print(" ");
        //     }
            
        //     //2nd part
        //      for(int j=1; j<=i; j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        /* solid rhombus */

        // int n=5;

        // for(int i=1; i<=n; i++)
        // {
        //     int spaces = n-i;

        //     for(int x=1; x<=spaces; x++)
        //     {
        //          System.out.print(" ");
        //     }
        //     for(int j=1; j<=n; j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        /* Number pyramid */
        // int n=5;
        
        // for(int i=1; i<=n; i++)
        // {
        //     for(int j=1; j<=n-i; j++)
        //     {
        //         System.out.print(" "); 
        //     }
        //     for(int x=1; x<=i; x++)
        //     {
        //         System.out.print(i+" ");
        //     }
        //     System.out.println();
        // }

        /* palindromic pattern */

        // int n=5;

        // for(int i=1; i<=n; i++)
        // {
        //     //spaces
        //     for(int j=1; j<=n-i; j++)
        //     {
        //         System.out.print(" ");
        //     }
        //     //1st half numbers
        //     for(int x=i; x>=1; x--)
        //     {
        //         System.out.print(x);
        //     }
        //     // 2nd half numbers

        //     for(int m=2; m<=i; m++)
        //     {
        //         System.out.print(m);
        //     }
        //     System.out.println();
        // }

        /* Diamond pattern */

        int n=4;

        //upper half
        for(int i=1; i<=n; i++)
        {
            //spaces
            for(int j=1; j<=n-i; j++)
            {
                System.out.print(" ");
            }
            //stars
            for(int x=1; x<=2*i-1; x++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        //Lowar half

        for(int i=n; i>=1; i--)
        {
            //spaces
            for(int j=1; j<=n-i; j++)
            {
                System.out.print(" ");
            }
            //stars
            for(int x=1; x<=2*i-1; x++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
