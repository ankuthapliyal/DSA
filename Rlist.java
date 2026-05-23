public class Rlist {
       
    Node head;
    private int size;

    Rlist() {
        this.size = 0;
    }
    class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    // Add first
    void addFirst(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = newnode;
            return;
        }

        newnode.next = head;
        head = newnode;
    }

    // Add last
    void addLast(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = newnode;
            return;
        }

        Node currnode = head;
        while (currnode.next != null) {
            currnode = currnode.next;
        }

        currnode.next = newnode;
    }

    // Print
    void printList() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }

        Node currnode = head;
        while (currnode != null) {
            System.out.print(currnode.data + " -> ");
            currnode = currnode.next;
        }

        System.out.println("NULL");
    }

    //Delete firat
    void deleteFirst(){
        if(head == null){
            System.out.println("The list is empty!");
            return;
        }
        size--;

        head = head.next;
    }

    //Delete last
    void deleteLast(){
        if(head == null){
            System.out.println("The list is empty!");
            return;
        }
        size--;
        if(head.next == null){
           head = null;
           return; 
        }
        Node secondLast = head;
        Node lastNode = head.next;

        while(lastNode.next != null){
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }

        secondLast.next = null;
    }

    int getsize(){
        return  size;
    }

    // void reverseIterate(){
    //   if(head == null || head.next == null){
    //         return;
    //     }
    //     Node prevNode = head;
    //     Node currNode = head.next;
        
    //     while(currNode != null){
    //         Node nextNode = currNode.next;
    //         currNode.next = prevNode;

    //         //update
    //         prevNode = currNode;
    //         currNode = nextNode;
    //     }

    //     head.next = null;
    //     head = prevNode;
    // }

    Node reversRecursive(Node head){
        if(head == null || head.next == null){
            return head;
        }
        Node newHead = reversRecursive(head.next);
        head.next.next = head;
        head.next = null;

        return newHead;
    }

    public static void main(String[] args) {
        Rlist ll = new Rlist(); // correct class

        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.printList();
        ll.addFirst(0);
        ll.deleteFirst();
        ll.deleteLast();
        ll.getsize();

        // ll.reverseIterate();
        // ll.printList();
        ll.head = ll.reversRecursive(ll.head);
        ll.printList();
    }
}
