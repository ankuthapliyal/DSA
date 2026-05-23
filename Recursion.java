public class Recursion {
    // public static void printnumber(int n){
    // // if(n==0){
    // // return;
    // // }
    // if(n==6){
    // return;
    // }
    // System.out.println(n);
    // // printnumber(n-1);
    // printnumber(n+1);
    // }
    // public static void main(String[] args) {
    // //int n = 5;
    // int n = 1;
    // printnumber(n);
    // }

    /* Print sum of n natural number */

    // public static void printsum(int i, int n, int sum){

    // if(i == n) // base case
    // {
    // sum += i;
    // System.out.println(sum);
    // return;
    // }
    // sum += i;
    // printsum(i+1, n, sum);
    // System.out.println(i);
    // }
    // public static void main(String[] args) {
    // printsum(1, 5, 0);

    // }

    /* factorial of number n */

    // public static int factorial(int n){

    // if(n==1 || n==0){ //bace case
    // return 1;
    // }
    // // int fact_nm1 = factorial(n-1);
    // // int fact_n = n * fact_nm1;
    // // return fact_n;
    // int num = n * factorial(n-1);
    // return num;
    // }

    // public static void main(String[] args) {

    // int ans = factorial(5);
    // System.out.println(ans);

    // }

    /* print fibonacci sequence */

    // public static int fibonacci(int n){
    // if(n==0 || n==1)
    // {
    // return n;
    // }
    // int num = fibonacci(n-1) + fibonacci(n-2);
    // return num;
    // }

    // public static void main(String[] args) {
    // int a = fibonacci(3);
    // System.out.println(a);
    // }

    /* print fibonacci sequence till nth term */

    // public static void fibonacci(int a, int b, int n){

    // if(n==0){
    // return;
    // }
    // int c = a + b;
    // System.out.println(c);
    // fibonacci(b, c, n-1);
    // }

    // public static void main(String[] args) {
    // int a = 0, b = 1;
    // System.out.println(a);
    // System.out.println(b);
    // int n = 7;
    // fibonacci(a, b, n-2);
    // }

    /* print x^n (stack hight = n) */

    // public static int calpower(int x, int n){
    // if(n==0){
    // return 1;
    // }
    // if(x==0){
    // return 0;
    // }

    // int ans = calpower(x, n-1);
    // int xpown = x * ans;
    // return xpown;
    // }

    // public static void main(String[] args) {
    // // int y = calpower(2, 5);
    // System.out.print("Stck power is: "+calpower(2, 4));
    // }

    /* print x^n (stack hight = logn) */

    public static int calpower(int x, int n) {
        if (n == 0) {
            return 1;
        }
        if (x == 0) {
            return 0;
        }
        if (n % 2 == 0) {
            return calpower(x, n / 2) * calpower(x, n / 2);
        } else {
            return calpower(x, n / 2) * calpower(x, n / 2) * x;
        }
    }

    public static void main(String[] args) {
        System.out.print("Stck power is: " + calpower(2, 5));

    }
}
