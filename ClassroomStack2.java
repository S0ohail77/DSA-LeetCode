
import java.util.*;
public class ClassroomStack2 {
    public static boolean isValid(String str){
        Stack<Character>s = new Stack<>();
        for(int i = 0; i< str.length(); i++){
            char ch = str.charAt(i);

            if(ch == '(' || ch == '{' || ch == '['){//opening
                s.push(ch);

            }else if(ch == ')' ||ch == '}' || ch == ']') {
                //closing
                if(s.isEmpty()){
                    return false;
                    
                }
                if((s.peek() == '('&& ch == ')')
                 ||(s.peek() =='{' && ch == '}')
                 ||(s.peek() == '[' && ch == ']') ){
                    s.pop();

                 }else{
                    return false;

                 }
            }
        }
        if(s.isEmpty()){
            return true;

        }else{
            return false;
        }
    }

    public static boolean isDuplicate(String str){//O(n)
        Stack<Character>s = new Stack<>();
         for(int i = 0; i< str.length(); i++){
            char ch = str.charAt(i);

            // closing
            if(ch == ')'){
                 int count = 0;
                while(s.pop() != '('){
                   
                   count++;
                    
                }
                if(count < 1){
                    return true;//duplicate

                }
            }else{
                //opening
                s.push(ch);
            }
         }
         return false;
    }

    public static void maxArea(int arr[]){
        int maxArea = 0;
        int nsr [] = new int[arr.length];
        int nsl[] = new int [arr.length];
        //next smaller right
        Stack<Integer> s = new Stack<>();
        for(int i = arr.length-1; i>=0; i--){
            while(!s.isEmpty() && arr[s.peek()]>= arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                //-1
                nsr[i] = arr.length;

            }else{
                //top
                nsr[i] = s.peek();


            }
            s.push(i);

        }
        //next smaller left 
        s = new Stack<>();
         for(int i = 0; i<arr.length; i++){
            while(!s.isEmpty() && arr[s.peek()]>= arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                //-1
                nsl[i] = -1;

            }else{
                //top
                nsl[i] = s.peek();


            }
            s.push(i);

        }
        //current area
        for(int i = 0; i<arr.length; i++){
           int height = arr[i];
           int widht = nsr[i] - nsl[i] -1;
           int currArea = height * widht;
           maxArea = Math.max(currArea, maxArea);

        }
        System.out.println("max area in histrogram = " +maxArea);

    }
    public static void main(String[] args) {
       int arr[]= {2, 1, 5, 6, 2, 3};
       maxArea(arr);
    }
}
