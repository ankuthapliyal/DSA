import java.util.ArrayList;
import java.util.Collections;

public class Array {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
      //  ArrayList<String> list1 = new ArrayList<String>();
        //ArrayList<Boolean> list2 = new ArrayList<Boolean>();

        // add elements
        list.add(0);
        list.add(2);
        list.add(3);

        System.out.println(list);

        //get element
        int element = list.get(1);
        System.out.println(element);

        //add element in between
        list.add(1,1);
        System.out.println(list);

        //set element
        list.set(0, 4);
        System.out.println(list);

        //delete element
        list.remove(0);
        System.out.println(list);

        //size
        int size = list.size();
        System.out.println(size);

        //loops
        for(int i=0; i<list.size(); i++){
            System.out.print(list.get(i)+" ");
        }

        //sorting
        Collections.sort(list);
    }

}
