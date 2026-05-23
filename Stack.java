public class Stack{
    
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            next = null;
        }
    }

    static class St{
       Node head;

       boolean isEmpty(){
        return head == null;
       }

       void puch(int data){
        Node newnode = new Node(data);

        if(isEmpty()){
            head = newnode;
            return;
        }
        newnode.next = head;
        head = newnode;
       }

       int pop(){
        if(isEmpty()){
            return  -1;
        }
        int top = head.data;
        head = head.next;
        return top;
       }

       int peek(){
           if(isEmpty()){
            return  -1;
        }
        return head.data;
       }
    }
    public static void main(String[] args) {
        St s = new St();
        s.puch(1);
        s.puch(2);
        s.puch(3);
        
         while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}