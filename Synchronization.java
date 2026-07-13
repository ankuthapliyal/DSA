
// class Table{
//     synchronized void printtable(int n){
//            for(int i=1; i<=10; i++){
//               System.out.println(i*n);
//            }
//     }
// }

// class Thread1 extends Thread{
//     Table t;
//     int n;
//     public Thread1(Table t, int n) {
//         this.t = t;
//         this.n = n;
//     }
    
//     public void run(){
//         t.printtable(n);
//     }
// }

// class Thread2  extends Thread{
//     Table t;
//     int n;

//     public Thread2(Table t, int n) {
//         this.t = t;
//         this.n = n;
//     }
//     public void run(){
//         t.printtable(n);
//     }
// }

/* 2 synchronized Block */
// class Test {
//     void table(int n){
//         synchronized (this) {  // synchornized block
//             for(int i=1; i<=10; i++){
//                 System.out.println(i*n);
//             }
//         }
//     }
// }

// class Thread1 extends Thread{
//     Test t;
//     int n;
//     public Thread1(Test t, int n) {
//         this.t = t;
//         this.n = n;
//     }
    
//     public void run(){
//         t.table(n);
//     }
// }

// class Thread2 extends Thread{
//     Test t;
//     int n;

//     public Thread2(Test t, int n) {
//         this.t = t;
//         this.n = n;
//     }
//     public void run(){
//         t.table(n);
//     }
//}

/* 3 Static Sychronization */

class Test{
    synchronized static void printt(int n){
        for(int i=1; i<=10; i++){
            System.out.println(i*n);
        }
    }
}

class Thread1 extends Thread{

    public void run(){
        Test.printt(4);
    }
}

class Thread2  extends Thread{
   
    public void run(){
        Test.printt(4);
    }
}
public class Synchronization {
    public static void main(String[] args) {
        //Table obj = new Table();
        // Test obj = new Test();
        // Thread1 t1 = new Thread1(obj, 2);
        // Thread2 t2 = new Thread2(obj, 3);
        // t1.start();
        // t2.start();
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();
        t1.start();
        t2.start();
        
    }
}
