class Student{
    String name;
    int age;

    public void printifo(String name){
        System.out.println(name);
    }

    public void printinfo(int age){
        System.out.println(age);
    }

    public void printifo(String name, int age){
        System.out.println(name + " " + age);
    }
}
public class Polymorphism {
       public static void main(String[] args) {
        
        Student s1 = new Student();
         s1.name = "Mohit";
         s1.age = 20;
         
         s1.printifo(s1.name, s1.age);
    }
}
