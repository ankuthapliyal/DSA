public class CarculrQ {
    
    static class Qu {
        int arr[];
        int size;
        int rear = -1;
        int front = -1;

        Qu(int n) {
            arr = new int[n];
            this.size = n;
        }

        boolean isEmpty() {
            return rear == -1 && front == -1;
        }

        boolean isFull(){
            return (rear+1) % size == front;
        }

        // enqueue O(n)
        void enqueue(int data) {
            if (isFull()) {
                System.out.println("Full Queue");
                return;
            }
            
            if(front == -1){
                front = 0;
            }
            rear = (rear + 1) % size;
            arr[rear] = data;
        }

        // dequeue O(1)
        int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            int result = arr[front];
            if(rear == front){
                rear = front = -1;
            }
            else{
                front = (front + 1) % size;
            }

            return result;
        }

        // peek
        int peek() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            return arr[front];
        }
    }

    public static void main(String[] args) {
        Qu q = new Qu(5);   

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        q.enqueue(5);

        System.out.println(q.dequeue());
        q.enqueue(6);
        System.out.println(q.dequeue());
        q.enqueue(7);
        // System.out.println(q.dequeue()); // 1
        // System.out.println(q.peek());    // 2

        while(!q.isEmpty()){
                System.out.println(q.peek());
                q.dequeue();
            }
    }
}
