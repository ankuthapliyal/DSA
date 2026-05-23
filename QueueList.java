public class QueueList {

   static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            next = null;
        }
    }
    static class Qu {
       Node head = null;
       Node tail = null;

        boolean isEmpty() {
            return head == null && tail == null;
        }

        // enqueue O(n)
        void enqueue(int data) {
            Node newnode = new Node(data);

            if(tail == null){
                tail = head = newnode;
                return;
            }
            tail.next = newnode;
            tail = newnode;
        }

        // dequeue O(1)
        int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

           int front = head.data;
           if(head == tail){
               tail = null;
           }
           head = head.next;

            return front;
        }

        // peek
        int peek() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            return head.data;
        }
    }

    public static void main(String[] args) {
        Qu q = new Qu();   
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        q.enqueue(5);


        // System.out.println(q.dequeue()); // 1
        // System.out.println(q.peek());    // 2

        while(!q.isEmpty()){
                System.out.println(q.peek());
                q.dequeue();
            }
    }
}
