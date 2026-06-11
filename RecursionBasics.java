public class RecursionBasics {
   


    //decreasing order
    public static void printDec(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }
        System.out.print(n + " ");
        printDec( n - 1);
    }


    // increasing order
    public static void printInc(int n) {
        if(n == 1){
            System.out.print(n + " ");
            return;
        }


        printInc( n - 1);
        System.out.print(n + " ");
    
    }
    public static int fact(int n){
        if(n == 0){
            return 1;
        }
        int fnm1 = fact(n-1);
        int fn = n*(fact(n-1));
        return fn;
    }

    public static int sum(int n){
        if(n == 1){
            return 1;
        }
        int snm1 = sum(n-1);
        int sn = n+ snm1;
        return sn;
    }

    //calculate nth term in fibonacci
    public static int fib(int n){
        if(n == 0 || n == 1){
            return n;
        }
        int fnm1 = fib(n-1);
        int fnm2 = fib(n-2);
        int fn = fnm1 + fnm2;
        return fn;
    }

    // array sort
    public static boolean isSorted(int arr[] , int i){
        if(i == arr.length-1){
            return true;
        }
        if(arr[i] > arr[i+1]){
            return false;

        }
        return isSorted(arr, i+1);
    }

    // WAF(wreite a function) to find the first occurence of an element in an array
    public static int FirstOcc(int arr[], int key, int i){
        if(i == arr.length){
           return -1;
        }
       if(arr[i] == key){
        return i;
       
       }
       return FirstOcc(arr, key, i+1);

    }

    //Last occurence
    public static int lastOcc(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        int isFound = lastOcc(arr, key, i+1);
        if(isFound == -1 && arr[i] == key){
            return i;
        }
        return isFound;
    }
        
    

    //print X^n
    public static int power(int x, int n){
        if(n == 0){
            return 1;
        }
        // int nm1 = power(x, n-1);
        // int nm = x* nm1;
        // return nm;

        
        return x*power(x, n-1);//short way
    }
    
    public static void main(String args[]){
       System.out.println(power(2, 10));
    }
}
