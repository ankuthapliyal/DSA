// class Bank{
//     double getratofinterest(){
//         return 0.0;
//     }
// }

// class SBI extends Bank{
//        @Override
//     double getratofinterest(){
//         return 5.5;
//     }
// }

// class ICICI extends Bank{
//        @Override
//     double getratofinterest(){
//         return 8.8;
//     }
// }

//Methdo overloding  compiletime polymorphism

class Addition{
    int sum(int a, int b){
         return  a + b;
    }

    void sum(double a, double b){
       System.out.println(a + b);
    }

    void sum(String a, String b){
        System.out.println(a+b);
    }
}
public class Method {
    public static void main(String[] args) {
        // SBI s = new SBI();
        // System.err.println("SBI interest: " +s.getratofinterest()); // method overriding
        
        // ICICI ic = new ICICI();
        // System.err.println("ICICI interest: " +ic.getratofinterest());

        // Runtime polymorphism
        // Bank myBank;

        // myBank = new SBI();
        // System.err.println("SBI interest: " +myBank.getratofinterest());

        // myBank = new ICICI();
        //  System.err.println("ICICI interest: " +myBank.getratofinterest());

        Addition a1 = new Addition();
        System.out.println(a1.sum(5,5));
        Addition a2 = new Addition();
        a2.sum("anku", "thapliyal");
        Addition a3 = new Addition();
        a3.sum(6.8, 5.43);
    }
} 
