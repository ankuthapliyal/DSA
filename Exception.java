public class Exception {
    public static void main(String[] args) {
        
        // int n = 10;
        // int m = 0;

        // try {
        //       int result = n/m;
        //       System.out.println("Result: " + result);
        // } 
        // catch (ArithmeticException e) {
        //     System.out.println("Cannot divede by zero..");
        // }
        // finally{
        //     System.out.println("The block alweys executed...");
        // }
        // System.out.println("Program continues....");

        // int age = 15;

        // if(age < 18){
        //     throw new ArithmeticException("NOt eligable for vote");
        // }

        // System.out.println("Eligable for vote");

        try {
              int c = 10 /0;
              System.out.println(c);
        }
         catch (ArithmeticException a) {

            System.out.println("cannot divede by zero");
        }

        try {
              int arr[] = {10,20,30,40,50};
              System.out.println(arr[6]);
        } 
        catch (ArrayIndexOutOfBoundsException b) {
            System.out.println("array limitation");
        }
    }
}
