public class OOPS4 {
    public static void main(String args[]){
        Student s1 = new Student();
        s1.name = "Sohail";
        s1.roll = 44;
        s1.pass = "asgf";
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;

        // Copy constructor
        Student s2 = new Student(s1);
        s2.pass = "xya"; // independent change
        s1.marks[2] = 100;

        // Printing copied marks
        for(int i = 0; i < 3; i++){
            System.out.println(s2.marks[i]);
        }
    }
}

class Student {
    String name;
    int roll; 
    String pass;
    int marks[];

    // Shallow Copy Constructor
    //Student(Student s1){
      //  this.marks = new int[3];
        //this.name = s1.name;
        //this.roll = s1.roll;
        //this.pass = s1.pass;

      //  for(int i = 0; i < 3; i++){
        //    this.marks[i] = s1.marks[i];
        //}
    //}

    //deep copy constructor
    Student(Student s1){
        this.name = s1.name;
        this.roll= s1.roll;
        this.marks = s1.marks;

        for(int i = 0; i<marks.length; i++){
            this.marks[i] = s1.marks[i];
        }
    }

    // Default constructor
    Student(){
        marks = new int[3];
        System.out.println("Constructor is called....");
    }

    // Overloaded constructors
    Student(String name){
        marks = new int[3];
        this.name = name;
    }

    Student(int roll){
        marks = new int[3];
        this.roll = roll;
    }
}
