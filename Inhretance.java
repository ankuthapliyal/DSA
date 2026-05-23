/* single */

// class shape{
//     public void area(){
//         System.out.println("displays area");
//     }
// }

// class Triangle extends shape{
//         public void area(int l, int h){
//             System.out.println(1/2*l*h);
//         }
// }

/* multi level */

// class shape{
//     public void area(){
//         System.out.println("displays area");
//     }
// }

// class Triangle extends shape{
//         public void area(int l, int h){
//             System.out.println(1/2*l*h);
//         }
// }

// class EquilateralTriangle extends Triangle{
//      public void area(int l, int h){
//             System.out.println(1/2*l*h);
//         }
// }

/* Hrarical */
class shape{
    public void area(){
        System.out.println("displays area");
    }
}

class Triangle extends shape{
        public void area(int l, int h){
            System.out.println((l*h)/2);
        }
}

class Circle extends shape{
    public void area(int r){
        System.out.println((3.14)*r*r);
    }
}

public class Inhretance {
   public static void main(String[] args) {
     Circle c1 = new Circle();
     c1.area(2);
     Triangle t1 = new Triangle();
     t1.area(2,4);
   } 
}
