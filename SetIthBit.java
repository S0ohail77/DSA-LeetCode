public class SetIthBit {
    public static int IthBit(int n , int i){
        int bitMask = 1<<i;
        return n|bitMask ;
        
    }
    public static void main(String args[]){
        System.out.println(IthBit(10, 2));

    }
}
     