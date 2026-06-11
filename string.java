
//string is the use to store a thing which can be a form of text.
// in java Strings are  IMMUTABLE(strings can't change).






import java.util.*;
public class string {
  public static void printletters(String str){
    for(int i = 0; i< str.length(); i++){
      System.out.print(str.charAt(i)+ " ");
      

    }
    System.out.println();
  }
    public static void main(String[] args) {
        char arr[] = { 'a', 'b', 'c', 'd'};
        String str = "abcd";
        String str2= new String("xyz");
        Scanner sc = new Scanner(System.in);

        String  name;
         name = sc.nextLine(); // next only print single line but nextLine can print total line.
        System.out.println(name);
        String fullname = "Sohail khan";
        System.out.println(fullname.length());//.length for count the total numbers of letters


       //concatenation

   // String firstName = "Sohail" ;
   // String lastName = "khan";
    //String fullName = firstName + " " + lastName;
   // printletters(fullName);

        
    }
    
}

