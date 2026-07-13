//By Extending thread Class
// class MyThread extends Thread {
//      @Override
//     public void run() {
//         System.out.println("Thread is running...");
//     }
// }

// By Implementing the Runnable Interface

// class MyThread implements Runnable {
//     @Override
//     public void run() {
//         System.out.println("Thread is running...");
//     }
// }

//Multiplethreading

class Thread1 extends Thread {
      @Override
    public void run() {
        for(int i = 1; i <= 3; i++) {
            System.out.println("Thread 1 : " + i);
            Thread.yield();
        }
    }
}

class Thread2 extends Thread {
     @Override
    public void run() {
       try{
         for(int i = 1; i <= 3; i++) {
            System.out.println("Thread 2 : " + i);
             Thread.sleep(1000);
        }
      }
      catch(InterruptedException e){

      }
    }
}

public class Multithreading {
    public static void main(String[] args) {
        // MyThread t1 = new MyThread();
        // t1.start();

        // Thread t1 = new Thread(new MyThread());
        // t1.start();
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();
        t1.start();
        t2.start();
    }
}
