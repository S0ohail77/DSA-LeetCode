public class Static {
    public static void main(String args[]){
        Student s1 = new Student();
        s1.SchoolName = "high school";
        
        Student s2 = new Student();
        System.out.println(s2.SchoolName);
        
        Student s3 = new Student();
        s3.name = "abcd";
        System.out.println(s3.name);

    }
}
class Student {
   int returnpercentage(int math, int phy, int chem){
    return (math+phy+chem)/3;
   }
    String name;
    int roll;

    static String SchoolName;

    void setName(String name){
       this.name = name;
    }
    void getName(){
        this.name = name;
    }
  
}
