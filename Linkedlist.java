
class Linkedlist {

    Node head;
    private int size;

    Linkedlist() {
        this.size = 0;
    }
    class Node {

        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    // Add first
    void addFirst(String data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = newnode;
            return;
        }

        newnode.next = head;
        head = newnode;
    }

    // Add last
    void addLast(String data) {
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

    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist(); // correct class

        ll.addFirst("a");
        ll.addFirst("is");
        ll.printList();

        ll.addLast("list");
        ll.printList();

        ll.addFirst("this");
        ll.printList();

        ll.deleteFirst();
        ll.printList();

        ll.deleteLast();
        ll.printList();

        System.out.println(ll.getsize());
    }
}
