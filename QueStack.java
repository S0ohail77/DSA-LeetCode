import java.util.*;
public class QueStack {
    public static void pushAtBottom(Stack<Integer>s, int data){
       if(s.isEmpty()){
        s.push(data);
        return;
       }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);

    }

    public static String reverString(String str){
        Stack<Character> s =  new Stack<>();
        int idx = 0;
        while(idx<str.length()){
        s.push(str.charAt(idx));
        idx++;
     
        }
        StringBuilder result = new StringBuilder();
        while(!s.isEmpty()){
            char curr = s.pop();
            result.append(curr);

        }
        return result.toString();
    }
    public static void reverseStack(Stack<Integer>s){
       if(s.empty()){
        return;
       }
        int top  = s.pop();
        reverseStack(s);
        pushAtBottom(s, top);
        
        
    }
    public static void printStack(Stack <Integer>s){
        while (!s.empty()) {
            System.out.println(s.pop());
            
        }
    }

    public static void stockSpan(int stock[] , int span[]){
        Stack<Integer> s = new Stack<>();
        span[0] = 1;
        s.push(0);
        for(int i = 1; i<stock.length; i++){
            int currPrice = stock[i];
            while(!s.isEmpty() && currPrice > stock[s.peek()]){
                s.pop();

            }
            if(s.isEmpty()){
                span[i] = i+1;
            }else{
                int prevHigh = s.peek();
                span[i] = i-prevHigh;

            }
            s.push(i);
        }
    }
    public static void main(String args[]){
   int stock [] = {100, 80, 60, 70, 61, 85, 100};
   int span [] = new int[stock.length];
   stockSpan (stock, span);
   for(int i = 0; i<span.length; i++){
        System.out.println(span[i]+" ");
   }
   
       
    }
}
