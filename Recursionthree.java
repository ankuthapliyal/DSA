
import java.util.ArrayList;

public class Recursionthree {

    // public static void printpermu(String str, String permutation){

    //      if(str.length()==0){
    //          System.out.println(permutation);
    //          return;
    //      }

    //     for(int i=0; i<str.length(); i++){
    //       char currchar = str.charAt(i);
    //       String newstr = str.substring(0, i) + str.substring(i+1);
    //       printpermu(newstr, permutation + currchar);
    //     }
    // }

    // public static void main(String[] args) {
    //     String str = "abc";
    //     printpermu(str, " ");
    // }

    /* count total paths in a msnze to move from(0,0) to (n,m) matrix */

    // public static int countpath(int i, int j, int n, int m){

    //     if(i==n || j==m){
    //         return 0;
    //     }
    //     if(i==n-1 && j==m-1){
    //         return 1;
    //     }
    //     //mone downwards
    //     int downpaths = countpath(i+1, j, n, m);

    //     //move right
    //     int rightpaths = countpath(i, j+1, n, m);
    //     return downpaths + rightpaths;
    // }

    // public static void main(String[] args) {
        
    //     int n = 3, m = 3;
    //    System.out.print("Totel path is :"+countpath(0, 0, n, m));
    // }

    /* place tiles of size 1*m in a floor of size n*m */
    // public static int placetiles(int n, int m){
       
    //     if(n==m){
    //         return 2;
    //     }
    //     if(n<m){
    //         return 1;
    //     }
    //     //verticall
    //     int vertplacement = placetiles(n-m, m);

    //     //horizontally
    //     int horplacement = placetiles(n-1, m);
        
    //     return vertplacement + horplacement;
    // }
    // public static void main(String[] args) {
    //     int n = 4 , m = 2;
    //    System.out.println("Totel tiles plsce is: "+ placetiles(n, m));
    // }

    /* find the number of ways in which you can invite n people to you party single or in pairs */

    // public static int callguests(int n){

    //     if(n<=1){
    //       return 1;
    //     }
    //     //single 
    //     int ways1 = callguests(n-1);

    //     //pairs
    //     int ways2 = (n-1) * callguests(n-2); 

    //     return ways1 + ways2;
    // } 
    // public static void main(String[] args) {
    //     int n = 4;
    //     System.out.print("Totle number of ways is: "+callguests(n));
    // }

    /* print all the subset od set odf first n natrural number */

     public static void printsubset(ArrayList<Integer> subset){
        for(int i=0; i<subset.size(); i++){
            System.out.print(subset.get(i)+" ");
        }
        System.out.println();
     }
     public static void findsubset(int n, ArrayList<Integer> subset){

        if(n==0){
            printsubset(subset);
            return;
        }
        //add 
        subset.add(n);
        findsubset(n-1, subset);

        //not add
        subset.remove(subset.size()-1);
        findsubset(n-1, subset);
     }
    public static void main(String[] args) {
        int n = 3;
        ArrayList<Integer>subset = new ArrayList<>();
        findsubset(n, subset);
    }
}
