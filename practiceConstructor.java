public class practiceConstructor {
    public static void main(String args[]){
        Student s1 = new Student();
        s1.name = "Sohail";
        s1.roll = 55;
        s1.marks[0] = 80;
        s1.marks[1] = 84;
        s1.marks[2] = 88;
        s1.pass = "abcd";


        
        
        Student s2 = new Student (s1);
        s2.marks[1] = 87;
        s2.pass = "asddf";
        System.out.println(s1.name);
        System.out.println(s1.roll);
        System.out.println(s2.pass);
        

        for(int i = 0; i<3; i++){
            System.out.println(s1.marks[i]);

            
        }


    }
}
class Student{
    String name;
    int roll;
    int marks[];
    String pass;

    Student(){
        this.marks = marks;

}
Student(Student s1){
    this.marks = s1.marks;
    this.name = s1.name;
    this.roll = s1.roll;
    this.pass = s1.pass;

}





}
