
import java.util.Stack;

public class StackArrayList {
    
//    static  class  Stack{
//        static  ArrayList<Integer> list = new ArrayList<>();
//              boolean isEmpty(){
//                return list.size()==0;
//             }

//             //push
//             void push(int data){
//                 list.add(data);
//             }
            
//             int pop(){
//                 if(isEmpty()){
//                     return -1;
//                 }
//                 int top = list.get(list.size()-1);
//                 list.remove(list.size()-1);
//                 return top;
//             }

//             int peek(){
//                 if(isEmpty()){
//                     return -1;
//                 }
//                 return list.get(list.size()-1);
//             }
//         }

        // public static void main(String[] args) {
        //     // Stack s = new Stack();
        //     Stack<Integer> s = new Stack<>();
        //     s.push(1);
        //     s.push(2);
        //     s.push(3);
        //     s.push(4);

        //     while(!s.isEmpty()){
        //         System.out.println(s.peek());
        //         s.pop();
        //     }
        // }

        /* Push at the bottom of Stack */
      static void pushatBottom(int data, Stack<Integer>s){
         if(s.isEmpty()){
            s.push(data);
            return;
         }  
        int top = s.pop();
        pushatBottom(data, s);
        s.push(top);
       }

       void reverse(Stack<Integer>s){

           if(s.isEmpty()){
            return;
           }
           int top = s.pop();
           reverse(s);
           pushatBottom(top, s);
       }

       public static void main(String[] args) {
         Stack<Integer> s = new Stack<>();
            s.push(1);
            s.push(2);
            s.push(3);
            s.push(4);


            while(!s.isEmpty()){
                System.out.println(s.peek());
                s.pop();
            }
       }
    }

