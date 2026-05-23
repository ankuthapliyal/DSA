
import java.util.LinkedList;

public class Listcollection {
   public static void main(String[] args) {
      LinkedList<String> list = new LinkedList<>();

      list.addFirst("is");
      list.addFirst("this");
      System.out.println(list);

      list.addLast("a");
      list.add("list");
      System.out.println(list);

      System.out.println(list.size());

      for(int i=0; i<list.size(); i++){
        System.out.print(list.get(i) + "->");
      }
      System.out.println("NULL");

      list.removeFirst();
      System.out.println(list);

      list.removeLast();
      System.out.println(list);

      list.remove(0);
      System.out.println(list);
   } 
}
