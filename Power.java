public class Power { //O(log n)

    public static int optimizedPower(int a, int n){
        if(n == 0){
            return 1;

        }
        int halfPower = optimizedPower(a, n/2);
        int halfPowerSq = halfPower *halfPower;

        // n is even
        if(n % 2 != 0){
            halfPowerSq = a*halfPowerSq;
        }
        return halfPowerSq;
    }


    public static int tilintProblem(int n){
        if( n == 0 || n ==1){
            return 1;
        }
        //kaam
        //vertical
    //    int fnm1 = tilintProblem(n-1);
        
    //    //horizantol 
    //    int fnm2 = tilintProblem(n -  2);

    //    int totalfnm = fnm1 + fnm2;
    //    return totalfnm;

       return tilintProblem(n-1) + tilintProblem(n-2);// Shortest way
    }


    public static void removeDuplicat(String str,int idx, StringBuilder newstr, boolean map[] ){
        //base case
        if(idx == str.length()){
            System.out.println(newstr);
            return;

        }
        // kaam
        char currChar = str.charAt(idx);

        if(map[currChar - 'a']== true){
            removeDuplicat(str, idx+1, newstr, map);
        }else{
            map[currChar - 'a' ]= true;
            removeDuplicat(str, idx+1, newstr.append(currChar), map);
        }
    }


    public static int friendsPairing(int n){
        // base case
        if(n==1 || n ==2){
            return n;
        }
        // kaam
        // choices
        // single
        //int fnm1 = friendsPairing(n-1);

        // // pair
        // int fnm2 = friendsPairing(n-2);
        // int pairWays = fnm1 * fnm2;
        // int totWays = (n-1) + pairWays;
        // return totWays;

        return friendsPairing(n-1) + (n-1) * friendsPairing(n-2);// Shortest way



        
    }

   

    public static void printBinary(int n, int lastPlace, String str){
      //base case
      if(n==0){
        System.out.println(str);
        return;
      }
      //kaam
      printBinary(n-1, 0, str+0);

      if(lastPlace == 0){
        printBinary(n-1, 1, str+1);
      }
    }
    public static void main(String[] args) {
        printBinary(3, 0, "");
     
    
}
}



















