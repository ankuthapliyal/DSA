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

    Student(){  // Non parametraze
        //System.out.println("constructor called");
    }

    // Student(String name, int age, int roll_no) {  // parametraze
    //     this.name = name;
    //     this.age = age;
    //     this.roll_no = roll_no;
    // }

    Student(Student s2){ // copy
        this.name = s2.name;
        this.age = s2.age;
        this.roll_no = s2.roll_no;
    }

    
}
public class Constructor {
    public static void main(String[] args) {
       // Student s1 = new Student("Anku Thapliyal", 20, 17);
       Student s1 = new Student();
       s1.name = " Anku Thapliyal";
       s1.age = 19;
       s1.roll_no = 17; 
        
       Student s2 = new Student(s1);
        s2.printinfo();
    }
}
