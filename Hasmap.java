
import java.util.*;
public class Hasmap {
    public static void main(String[] args) {
        //creating country(key), population(val)
        HashMap<String, Integer>map = new HashMap<>();

        // Insertion
        map.put("India", 120);
        map.put("US", 30);
        map.put("China", 150);
        
        System.out.println(map);
        map.put("China", 180);
        System.out.println(map);

        //Search
        if(map.containsKey("China")){
            System.out.println("Key is present in the map");
        }
        else{
            System.out.println("key is not present in the map");
        }
        //Value 
        System.out.println(map.get("China")); // key exists
        System.out.println(map.get("indonesia")); //key doesn't exist
 
        //Iterator
        int arr[] = {12, 13, 14, 15};
        for(int i=0; i<4; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int val: arr){
            System.out.print(val+" ");
        }
        System.out.println();

        for(Map.Entry<String,Integer> e :map.entrySet()){
            System.out.println(e.getKey());   
            System.out.println(e.getValue());      
        }

        Set<String> keys = map.keySet();
        for(String key : keys){
            System.out.println(key+" "+ map.get(key));
        }

        //Remove/delete
        map.remove("China");
        System.out.println(map);
    }
} 
