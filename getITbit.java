public class getITbit {
    public static int getBit(int n, int i){
        int bitMak = 1<<i;
      if((n&bitMak)==0){
        return 0;

      }else{
        return 1;
      }

    }
    public static int setBit(int n, int i){
        int bitMak = 1<<i;
        return n|bitMak;

    }
    public static int clearBit(int n, int i){
        int bitMak = ~(1<<i);
        return n & bitMak;
    }

    public static int updateBit( int n,int i, int newBit){
        //if(newBit==0){
        //    return clearBit(n, i);
        //}else{
        //    return setBit(n, i);
      //  }
        n = clearBit(n, i);
        int bitMak = newBit<<i;
        return n|bitMak;
      
    }
    public static int clearIbits(int n, int i){
        int bitMak = (~0)<<i;
        return n & bitMak;
    }

    public static int clearBitsinRange(int n, int i, int j){
      int a = ((~0)<<(j+1));
      int b = (1<<i)-1;
      int bitMak = a | b;
      return n & bitMak;

    }
    public static boolean isPowerTwo(int n){
      return (n&(n-1))==0;

    }

    public static int countSetbits(int n){
      int count=0;
      while (n>0){
        if((n&1 )!=0){//check our LSB (list significant bit)
          count++;
        }
        n = n>>1;

        
      }
      return count;
    }

    public static int fastExpo(int a, int n ){
      int ans = 1;
      while(n>0){
        if((n & 1)!=0){// check LSB
          ans = ans*a;

        }
        a = a*a;
        n = n>>1;

      }
      return ans;
    }
    public static void main(String args[]){

        System.out.println(fastExpo(3,5));
}

}
    

