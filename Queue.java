public class Queue {
    
      static class Qu {
        int arr[];
        int size;
        int rear = -1;

        Qu(int n) {
            arr = new int[n];
            this.size = n;
        }

        boolean isEmpty() {
            return rear == -1;
        }

        // enqueue O(1)
        void enqueue(int data) {
            if (rear == size - 1) {
                System.out.println("Full Queue");
                return;
            }

            rear++;
            arr[rear] = data;
        }

        // dequeue O(n)
        int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            int front = arr[0];
            for (int i = 0; i < rear; i++) {
                arr[i] = arr[i + 1];
            }

            rear--;
            return front;
        }

        // peek
        int peek() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            return arr[0];
        }
    }

    public static void main(String[] args) {
        Qu q = new Qu(5);   

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);

        // System.out.println(q.dequeue()); // 1
        // System.out.println(q.peek());    // 2

        while(!q.isEmpty()){
                System.out.println(q.peek());
                q.dequeue();
            }
    }
}
