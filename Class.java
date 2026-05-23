class Pen {
    String color;
    String type;

    public void writre(){
        System.out.println("Writing something");
    }

    public void printcolor(){
        System.out.println(this.color + this.type);
    }
}

class Student{
    String name;
    int age;
    int roll_no;

    public void printinfo(){
        //System.out.println("name: "+ this.name + " Age: " +  this.age + " Rollno: " +  this.roll_no);
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Roll No: " + this.roll_no);
    }
}
public class Class {
     public static void main(String[] args) {
         Pen p1 = new Pen();
         p1.color = " blue";
         p1.type = "gel";

        Pen p2 = new Pen();
        p2.color = " black";
        p2.type = "ballpen";

        p1.printcolor();
        p2.printcolor();

        Student s1 = new Student();
        s1.name = "Anku Thapliyal";
        s1.age = 19;
        s1.roll_no = 17;
        s1.printinfo();

     }
}
