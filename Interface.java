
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
// class Student{
//     String name;
//     static String college;

//     public static void changeCollege(){
//         college = "UTU";
//     }
// }

// interface Animal{
//     void sound();

// }

// class Dog implements Animal{
//     public void sound() {
//         System.out.println("Dog bark");
//     }
// }

// class Cat implements Animal{
//     public void sound(){
//         System.out.println("Cat mioue");
//     }
// }

 /*  Multiple inheritance using interface */

 interface Camera{
    void takePhoto();
 }

 interface Musicplayer{
    void playMusic();
 }

 class Test implements Camera,Musicplayer{
    public void takePhoto(){
        System.out.println("Taking Photo");
    }

    public void playMusic(){
        System.out.println("Playing Music");
    }
 }
public class Interface {
    public static void main(String[] args) {
        // Student.college  = " THDC-IHET";
        // Student s1 = new Student();
        // s1.name = "Anku thapliyal";
        // System.out.println(s1.name);
        // Dog d = new Dog();
        // d.sound();
        // Cat c = new Cat();
        // c.sound();

        Test t = new Test();
        t.takePhoto();
        t.playMusic();
    }
}
