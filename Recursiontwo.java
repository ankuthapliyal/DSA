

/*Towar of hanoi */
public class Recursiontwo {
//   public static void Towerofhanoi(int n, String src, String helper, String dest){
    
//     if(n==1){
//         System.out.println("Transfer disk "+ n + " from "+ src+ " to "+ dest);
//         return;
//     }
//     Towerofhanoi(n-1,src,dest, helper);
//      System.out.println("Transfer disk "+ n + " from "+ src+ " to "+ dest);
//      Towerofhanoi(n-1, helper, src, dest);
//   }
  
//   public static void main(String[] args) {
//     int n = 3;
//     Towerofhanoi(n, "Surse", "Helper", "Destination");
//   }

/* Print string reverse */

  // public static void printreve(String str, int index){
  
  //   if(index == 0)
  //   {
  //       System.out.print(str.charAt(index));
  //       return;
  //   }
  //     System.out.print(str.charAt(index));
  //     printreve(str, index-1); 
  // }

  //  public static void main(String[] args) {
  //   String str ="abcd";
  //   printreve(str, str.length()-1);
  // }

  /* find the 1st & last occurance of an elementin string */
  
  // public static int first = -1;
  // public static int last = -1;

  // public static void findoccurance(String str, int index, char element){
    
  //   if(index == str.length()){ //base case
  //     System.out.println(first);
  //     System.out.println(last);
  //     return;
  //   }

  //   char currchar = str.charAt(index);
  //   if(currchar==element){
  //     if(first==-1){
  //       first = index;
  //     }
  //     else{
  //       last = index;
  //     }
  //   }
  //   findoccurance(str, index+1, element);
  // }
  
  // public static void main(String[] args) {
  //   String str = "abaacdaefaah";
  //   findoccurance(str, 0,'a');
  // }

  /* Array is sorted  */
  // public static boolean issoted(int arr[], int index){
     
  //   if(index==arr.length-1){//base case
  //       return true;
  //   }
  //   if(arr[index]>=arr[index+1]){
  //     //array is unsorted
  //    return false;
  //   }
  //   return issoted(arr, index+1);
  // }

  // public static void main(String[] args) {
  //   int arr[] = {1,2,3,4,5,5};
  //   System.out.println(issoted(arr, 0));
  // }

  /* move all 'x' to the end of the string "axbcxxd" */

  // public static void moveallx(String str, int index, int count, String newString){
    
  //   if(index==str.length()){  // base case 
  //     for(int i=0; i<count; i++)
  //     {
  //         newString += 'x';
  //     }
  //     System.out.println(newString);
  //     return;
  //   }
  //   char currchar = str.charAt(index);
  //   if(currchar=='x'){
  //     count++;
  //     moveallx(str, index+1, count, newString);
  //   }
  //   else{
  //     newString += currchar; //newstring = newstring + currchar
  //     moveallx(str, index+1, count, newString);
  //   }
  // }
  // public static void main(String[] args) {
  //     String str = "axbcxxd";
  //     moveallx(str, 0, 0, " ");
  // }

  /*Remove duplicates in a string */

  // public static boolean[] map = new boolean[26];

  // public static void removeduplicate(String str, int index, String newString){

  //   if(index == str.length()){
  //     System.out.println(newString);
  //     return;
  //   }
  //   char currchar = str.charAt(index);

  //   if(map[currchar - 'a']==true){
  //       removeduplicate(str, index+1, newString);
  //   }
  //   else{
  //     newString += currchar;
  //     map[currchar - 'a'] = true;
  //     removeduplicate(str, index+1, newString);
  //   }
  // }

  // public static void main(String[] args) {
  //   String str = "abbccda";
  //   removeduplicate(str, 0, " ");
  // }

  /*print all the subsequences of a string */

  //  public static void subsequences(String str, int index, String newString, HashSet<String> set){
    
  //     if(index == str.length()){  // base case
  //       if(set.contains(newString)){
  //          return;
  //       } 
  //       else{
  //              System.out.println(newString);
  //              set.add(newString);
  //              return;
  //           }
  //   }
  //    char currchar = str.charAt(index);
  //    // to be
  //    subsequences(str, index+1, newString+currchar, set);

  //    //or not to be
  //    subsequences(str, index+1, newString, set);
  //  }

  //  public static void main(String[] args) {
  //   String str = "aaa";
  //   HashSet<String> set = new HashSet<>();
  //  subsequences(str, 0, " ", set);
  // }

  /*Print keyped combination */
  public static String[] keyped = {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};

  public static void printcobination(String str, int index, String combination){

    if(index == str.length()){
      System.out.println(combination);
      return;
    }
    char currchar = str.charAt(index);
    String mapping = keyped[currchar - '0'];

    for(int i=0; i<mapping.length(); i++){
      printcobination(str, index+1, combination+mapping.charAt(i));
    }
  }

  public static void main(String[] args) {
    String str = "23";
    printcobination(str, 0, " ");
  }
}
