// interface  Animal{
//      void walk();
        
// }
// interface Herbivore{

// }

// class Horse implements Animal, Herbivore{
//     public void walk(){
//         System.out.println("walks on 4 legs");
//     } 
// }

// static keyword
class Student{
    String name;
    static String college;

    public static void changeCollege(){
        college = "UTU";
    }
}
public class Interface {
    public static void main(String[] args) {
        Student.college  = " THDC-IHET";
        Student s1 = new Student();
        s1.name = "Anku thapliyal";
        System.out.println(s1.name);
    }
}
