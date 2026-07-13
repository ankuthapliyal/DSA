class Student{
    // String name;
    // int age;
    // int roll_no;

    // public void printinfo(){
    //     //System.out.println("name: "+ this.name + " Age: " +  this.age + " Rollno: " +  this.roll_no);
    //     System.out.println("Name: " + this.name);
    //     System.out.println("Age: " + this.age);
    //     System.out.println("Roll No: " + this.roll_no);
    // }

    // Student(){  // Non parametraze
    //     //System.out.println("constructor called");
    // }

    // // Student(String name, int age, int roll_no) {  // parametraze
    // //     this.name = name;
    // //     this.age = age;
    // //     this.roll_no = roll_no;
    // // }

    // Student(Student s2){ // copy
    //     this.name = s2.name;
    //     this.age = s2.age;
    //     this.roll_no = s2.roll_no;
    // }
    
    String name;
    int age;
    String course;

    // Constructor 1
    Student(String name) {
        this(name, 18);
        System.out.println("Constructor 1 Called");
    }

    // Constructor 2
    Student(String name, int age) {
        this(name,age, "Not Assigned");
        System.out.println("Constructor 2 Called");
    }

    // Constructor 3
    Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
        System.out.println("Constructor 3 Called");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}

public class Constructor {
    public static void main(String[] args) {
       // Student s1 = new Student("Anku Thapliyal", 20, 17);
    //    Student s1 = new Student();
    //    s1.name = " Anku Thapliyal";
    //    s1.age = 19;
    //    s1.roll_no = 17; 
        
    //    Student s2 = new Student(s1);
    //     s2.printinfo();

         System.out.println("--- Creating s1 with Student(name) ---");
         Student s1 = new Student("Anku");
         s1.display();

        System.out.println("\n--- Creating s2 with Student(name, age) ---");
        Student s2 = new Student("Sonu", 20);
        s2.display();

        System.out.println("\n--- Creating s3 with Student(name, age, course) ---");
        Student s3 = new Student("Mohit", 22, "Computer Science");
        s3.display();
    }
}

