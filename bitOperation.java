 import java.util.*;
public class bitOperation{

public static int getBit(int n, int i){
    int BitMask = 1<<i;
    if((n&BitMask) == 0){
        return 0;
    }else{
        return 1;
    }
}

public static int setBit(int n, int i){
    int BitMask = 1<<i;
    return n | BitMask;
}

public static int clearBit(int n, int i){
    int Bitmask = (~(1<<i));
    return (n & Bitmask);
}

public static int updateBit(int n, int i, int newBit){
    // if(newBit == 0){
    //     return clearBit(n,i);
    // }else{
    //     return setBit(n,i);
    // }

    n = clearBit(n,i);
    int BitMask = newBit << i;
    return (n | BitMask);
}

public static int clearIbits(int n, int i){
    int BitMask = ~(0)<<i;
    return n & BitMask; 
}

public static int clearBitsinRange(int n, int i, int j){
    int a = ((~0)<<(j+1));
    int b = ((1<<i)-1);
    int BitMask = (a|b);
    return n & BitMask;
}

// 8421 1101
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print(clearBitsinRange(10,2,4));
}

 {
    
}
}