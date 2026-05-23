
import java.util.HashMap;



public class Unionof2array { 
    // static void  union(int arr1[], int arr2[]){//O(n) return hashset size
    //     HashSet<Integer> set = new HashSet<>();
 
    //     for(int i=0; i<arr1.length; i++){
    //         set.add(arr1[i]);
    //     }

    //     for(int j=0; j<arr2.length; j++){
    //         set.add(arr2[j]);
    //     }

    //     // return set.size(); return hashset size
    //     for(int val: set){
    //         System.out.print(val + " ");
    //     }
    // }
    // static void  intersction(int arr1[], int arr2[]){
    //       HashSet<Integer> set = new HashSet<>();
    //       int count = 0;

    //       for(int i=0; i<arr1.length; i++){
    //         set.add(arr1[i]);
    //     }

    //       for(int j=0; j<arr2.length; j++){
    //         if(set.contains(arr2[j])){
    //             System.out.print(arr2[j]+" "); //print
    //             count++;

    //             set.remove(arr2[j]);
    //         }
    //     }
    //    // return count;// intersection no sum
    // }

    // public static void main(String[] args) {
    //     int arr1[] = {7, 3, 9};
    //     int arr2[] = {6, 3, 9, 2, 9, 4};
    //     //System.out.println(union(arr1, arr2));
    //     //union(arr1, arr2);
    //     intersction(arr1, arr2);
    //   //  System.out.println(intersction(arr1, arr2));
    // }

    /*Itinerary from Tickets */

    // static String getStart(HashMap<String, String> tick){
    //        HashMap<String, String> reMap = new HashMap<>();

    //        for(String key : tick.keySet()){  
    //         reMap.put(tick.get(key), key);   //key-> key : val -> tick.get(key)
    //        }

    //        for(String key : tick.keySet()){
    //           if(!reMap.containsKey(key)){
    //             return key;
    //           }
    //        }

    //        return null;
    //     }
    // public static void main(String[] args) {
    //     HashMap<String, String> tickets = new HashMap<>();
    //     tickets.put("Chennai", "Bengaluru");
    //     tickets.put("Mumbai", "Delhi");
    //     tickets.put("Goa", "Chennai");
    //     tickets.put("Delhi", "Goa");

    //     String start = getStart(tickets);

    //     while(tickets.containsKey(start)){
    //         System.out.print(start+ "->");
    //         start = tickets.get(start);
    //     }
    //     System.out.println(start);
    // }

    /* Subarray sub equal to k */

    public static void main(String[] args) {
        int arr[] = {10, 2, -2, -20, 10};
        int k = -10;
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0,1); // empty subarray
        int ans = 0;
        int sum = 0;

        for(int j=0; j<arr.length; j++){
             sum+= arr[j];

             if(map.containsKey(sum-k)){
                ans += map.get(sum-k);
             }

             if(map.containsKey(sum)){
                map.put(sum, map.get(sum) + 1);
             }
             else{
                map.put(sum, 1);
             }
        }

        System.out.println(ans);
    }
}
