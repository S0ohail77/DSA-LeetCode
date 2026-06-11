public class stringbuilder {
    public static void main(String args[]){
        StringBuilder sb = new StringBuilder("");
        for(char ch = 'a'; ch<='z'; ch++){
            sb.append(ch);

        }//abcdefghijklmnopqrstuvwxyz

        //O(26)current time complexity 

     //O(n^2) time complexity if we use String
        System.out.println(sb);

    }
    
}
