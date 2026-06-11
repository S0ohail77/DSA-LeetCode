public class CopyConstructor {
    public static void main(String args[]){
        Student s1 = new Student();
        s1.name = "Sohail";
        s1.roll = 456;
        s1.passowrd = "abcd";
        s1.marks[0] = 100;
        s1.marks[1]= 80;
        s1.marks[2]= 90; 

        Student s2 = new Student(s1);
        s2.passowrd = "xyz";
        s1.marks[2] = 100;

        for(int i = 0; i<3; i++){
        System.out.println(s2.marks[i]);
    }
        
       
    }
}
class Student{
    String name;
    int roll;
    String passowrd;
    int marks[];

    

    Student(){
          this.marks = new int[3];
    }
    //copy constructor 
    Student(Student s1){
        this.marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        this.passowrd = s1.passowrd;
       
    }
    Student(String name){
        this.marks = new int [3];
        this.name = name;

    }
    Student(int roll){
        this.marks = new int[3];
        this.roll = roll;

    }
    

}
 