
import java.util.HashSet;
import java.util.Iterator;

public class Hashing {
    public static void main(String[] args) {
       //creating 
       HashSet<Integer> set = new HashSet<>();

       //insert
       set.add(1);
       set.add(2);
       set.add(3);
       set.add(1);

       //Search-contains
       if(set.contains(1)){
        System.out.println("Set contains 1");
       }
       if(!set.contains(6)){
          System.out.println("dose not contain...");
       }

       //Delete
       set.remove(1);
       if(!set.contains(1)){
        System.out.println("dose not contain 1 - we deleted 1...");
       }
       //Size of set
       System.out.println("Size of set is: "+ set.size());
       
       //print all elelments of set
       System.out.println(set);

       //iterator
       Iterator it = set.iterator();
       // heaNext; next
       while(it.hasNext()){
        System.out.println(it.next());
       }
    }
}
